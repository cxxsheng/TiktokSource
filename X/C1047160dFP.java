package X;

import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentPostingManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentPublishLimit;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047160dFP implements ICommentPostingManager {
    public static Integer LIZIZ;
    public static final C1047160dFP LIZ = new C1047160dFP();
    public static final Map<String, C1047170dFQ> LIZJ = new HashMap();

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void remove(Comment comment) {
        if (comment == null) {
            return;
        }
        ((HashMap) LIZJ).remove(comment.getFakeId());
    }

    public static Comment LIZJ(Comment comment) {
        if (comment == null) {
            return null;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null) {
            return null;
        }
        return c1047170dFQ.LJFF;
    }

    public static AbstractC1049810dJg LIZLLL(Comment comment) {
        if (comment == null) {
            return null;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null) {
            return null;
        }
        return c1047170dFQ.LIZLLL;
    }

    public static boolean LJ(Comment comment) {
        if (comment == null) {
            return false;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null || c1047170dFQ.LIZ != 2) {
            return false;
        }
        return true;
    }

    public final boolean LJFF(Comment comment) {
        if (!LJ(comment) && !isRetrying(comment) && !isDuringPosting(comment)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final Comment getFakeComment(String str) {
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(str);
        if (c1047170dFQ != null) {
            return c1047170dFQ.LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final int getPosition(Comment comment) {
        if (comment == null) {
            return -1;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null) {
            return -1;
        }
        return c1047170dFQ.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final boolean isRetrying(Comment comment) {
        if (comment == null) {
            return false;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null || c1047170dFQ.LIZ != 3) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Comment comment) {
        boolean z;
        int i = C1042140d7J.LIZIZ;
        if (comment != null && (comment.getCommentType() == 224 || comment.getCommentType() == 225 || comment.getCommentType() == 226 || comment.getCommentType() == 227 || comment.getCommentType() == 228 || comment.getCommentType() == 229)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static void LJII(Comment comment) {
        C1047170dFQ c1047170dFQ;
        if (comment == null) {
            return;
        }
        Map<String, C1047170dFQ> map = LIZJ;
        String fakeId = comment.getFakeId();
        HashMap map2 = (HashMap) map;
        C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
        if (c1047170dFQ2 != null) {
            c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 0, null, 0, null, 0, 0, 95);
        } else {
            c1047170dFQ = new C1047170dFQ(0, (Comment) null, 0, (AbstractC1049810dJg) null, 0, 0, 95);
        }
        map2.put(fakeId, c1047170dFQ);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void commentRetrySendMob(Integer num) {
        int iIntValue;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("image_count", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_retry_send", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.PublishCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.PublishCommentStatistics", "commentRetrySendMob", "(Ljava/lang/Integer;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final boolean isDuringPosting(Comment comment) {
        int i;
        if (comment == null) {
            return false;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null || 1 > (i = c1047170dFQ.LIZ) || i >= 4 || c1047170dFQ.LIZJ < 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setFailed(Comment comment) {
        C1047170dFQ c1047170dFQ;
        if (comment == null) {
            return;
        }
        Map<String, C1047170dFQ> map = LIZJ;
        String fakeId = comment.getFakeId();
        HashMap map2 = (HashMap) map;
        C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
        if (c1047170dFQ2 != null) {
            c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 2, null, 0, null, 0, 0, 126);
        } else {
            c1047170dFQ = new C1047170dFQ(2, (Comment) null, 0, (AbstractC1049810dJg) null, 0, 0, 126);
        }
        map2.put(fakeId, c1047170dFQ);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setPosted(Comment comment) {
        C1047170dFQ c1047170dFQ;
        if (comment == null) {
            return;
        }
        Map<String, C1047170dFQ> map = LIZJ;
        String fakeId = comment.getFakeId();
        HashMap map2 = (HashMap) map;
        C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
        if (c1047170dFQ2 != null) {
            c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 4, null, 0, null, 0, 0, 126);
        } else {
            c1047170dFQ = new C1047170dFQ(4, (Comment) null, 0, (AbstractC1049810dJg) null, 0, 0, 126);
        }
        map2.put(fakeId, c1047170dFQ);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setPosting(Comment comment) {
        C1047170dFQ c1047170dFQ;
        if (comment == null) {
            return;
        }
        Map<String, C1047170dFQ> map = LIZJ;
        String fakeId = comment.getFakeId();
        HashMap map2 = (HashMap) map;
        C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
        if (c1047170dFQ2 != null) {
            c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 1, null, 0, null, 0, 0, 126);
        } else {
            c1047170dFQ = new C1047170dFQ(1, (Comment) null, 0, (AbstractC1049810dJg) null, 0, 0, 126);
        }
        map2.put(fakeId, c1047170dFQ);
    }

    public static int LIZ(FragmentActivity fragmentActivity) {
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJII(fragmentActivity)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060198);
        }
        if (CommentServiceImpl.LLLL().LJJIJIL(fragmentActivity)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060097);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.TextReverse3);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setComment(Comment comment) {
        String replyToUserId;
        CommentAudioStruct commentAudio;
        String content;
        String vid;
        String content2;
        if (comment == null) {
            return;
        }
        HashMap map = (HashMap) LIZJ;
        C1047170dFQ c1047170dFQ = (C1047170dFQ) map.get(comment.getFakeId());
        if (c1047170dFQ != null) {
            Comment comment2 = c1047170dFQ.LIZIZ;
            String replyToUserId2 = comment.getReplyToUserId();
            if ((replyToUserId2 == null || replyToUserId2.length() == 0) && comment2 != null && (replyToUserId = comment2.getReplyToUserId()) != null && replyToUserId.length() != 0) {
                comment.setReplyToUserId(comment2.getReplyToUserId());
            }
            CommentAudioStruct commentAudio2 = comment.getCommentAudio();
            CommentAudioStruct commentAudioStruct = null;
            if ((commentAudio2 == null || (content2 = commentAudio2.getContent()) == null || content2.length() == 0) && comment2 != null && (commentAudio = comment2.getCommentAudio()) != null && (content = commentAudio.getContent()) != null && content.length() != 0) {
                CommentAudioStruct commentAudio3 = comment2.getCommentAudio();
                if (commentAudio3 != null) {
                    CommentAudioStruct commentAudio4 = comment.getCommentAudio();
                    if (commentAudio4 != null) {
                        vid = commentAudio4.getVid();
                    } else {
                        vid = null;
                    }
                    CommentAudioStruct commentAudioStructCopy = commentAudio3.copy(vid, commentAudio3.content, commentAudio3.wave, commentAudio3.duration);
                    if (commentAudioStructCopy != null) {
                        commentAudioStructCopy.setLocal(true);
                        commentAudioStruct = commentAudioStructCopy;
                    }
                }
                comment.setCommentAudio(commentAudioStruct);
            }
            map.put(comment.getFakeId(), C1047170dFQ.LIZ(c1047170dFQ, 0, comment, 0, null, 0, 0, 125));
            return;
        }
        map.put(comment.getFakeId(), new C1047170dFQ(0, comment, 0, (AbstractC1049810dJg) null, 0, 0, 125));
    }

    public static void LJIIIIZZ(int i, Comment comment) {
        C1047170dFQ c1047170dFQ;
        if (comment == null) {
            return;
        }
        Map<String, C1047170dFQ> map = LIZJ;
        String fakeId = comment.getFakeId();
        HashMap map2 = (HashMap) map;
        C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
        if (c1047170dFQ2 != null) {
            c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 0, null, 0, null, i, 0, 111);
        } else {
            c1047170dFQ = new C1047170dFQ(0, (Comment) null, 0, (AbstractC1049810dJg) null, i, 0, 111);
        }
        map2.put(fakeId, c1047170dFQ);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setPosition(Comment comment, int i) {
        C1047170dFQ c1047170dFQ;
        if (comment == null) {
            return;
        }
        Map<String, C1047170dFQ> map = LIZJ;
        String fakeId = comment.getFakeId();
        HashMap map2 = (HashMap) map;
        C1047170dFQ c1047170dFQ2 = (C1047170dFQ) map2.get(comment.getFakeId());
        if (c1047170dFQ2 != null) {
            c1047170dFQ = C1047170dFQ.LIZ(c1047170dFQ2, 0, null, i, null, 0, 0, 123);
        } else {
            c1047170dFQ = new C1047170dFQ(0, (Comment) null, i, (AbstractC1049810dJg) null, 0, 0, 123);
        }
        map2.put(fakeId, c1047170dFQ);
    }

    public static void LJIIIZ(Comment comment, TextView textView) {
        FragmentActivity fragmentActivity;
        int iIntValue;
        Integer num;
        if (comment == null || textView == null) {
            return;
        }
        Activity activity = ViewUtils.getActivity(textView);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        C964470b62 c964470b62LIZIZ = LIZIZ(fragmentActivity, comment);
        if (c964470b62LIZIZ != null && (num = c964470b62LIZIZ.LIZ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 8;
        }
        textView.setVisibility(iIntValue);
        if (c964470b62LIZIZ != null) {
            if (c964470b62LIZIZ.LIZIZ != null) {
                textView.setTextColor(c964470b62LIZIZ.LIZIZ.intValue());
            } else if (c964470b62LIZIZ == null) {
                return;
            }
            if (c964470b62LIZIZ.LIZJ != null) {
                textView.setText(c964470b62LIZIZ.LIZJ);
            }
        }
    }

    public static C964470b62 LIZIZ(FragmentActivity fragmentActivity, Comment comment) {
        int i;
        int i2;
        String string;
        int i3;
        Integer numValueOf = null;
        if (comment == null || fragmentActivity == null) {
            return null;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null) {
            i2 = 8;
        } else {
            if ((!LJI(comment) || c1047170dFQ.LIZ != 1) && (i = c1047170dFQ.LIZ) != 3) {
                if (i == 2) {
                    if (CommentFeatureSettingsForPublishTips.LIZ() && C1044550dBC.LIZIZ(comment)) {
                        i2 = 0;
                        numValueOf = Integer.valueOf(LIZ(fragmentActivity));
                        string = fragmentActivity.getString(R.string.__res_0x7f11169f);
                    } else {
                        i2 = 0;
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060156));
                        string = fragmentActivity.getString(R.string.__res_0x7f1116a1);
                    }
                } else {
                    i2 = 8;
                }
            } else {
                i2 = 0;
                numValueOf = Integer.valueOf(LIZ(fragmentActivity));
                if (LJI(comment)) {
                    i3 = R.string.__res_0x7f1116a3;
                } else {
                    i3 = R.string.__res_0x7f1116a0;
                }
                string = fragmentActivity.getString(i3);
            }
            return new C964470b62(i2, numValueOf, string);
        }
        string = null;
        return new C964470b62(i2, numValueOf, string);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final long publishFailDelayTime(Comment comment, Exception exc) {
        Integer numValueOf;
        CommentResponse commentResponse;
        if (comment == null) {
            return 0L;
        }
        if (exc != null && (exc instanceof ApiServerException)) {
            try {
                if (((Boolean) CommentFeatureSettingsForCommentPublishLimit.LIZ.getValue()).booleanValue()) {
                    Object rawResponse = ((ApiServerException) exc).getRawResponse();
                    numValueOf = null;
                    if ((rawResponse instanceof CommentResponse) && (commentResponse = (CommentResponse) rawResponse) != null) {
                        numValueOf = commentResponse.LJJZ();
                    }
                } else {
                    numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(new JSONObject(((ApiServerException) exc).getResponse()), "comment_publish_retry_time_interval"));
                }
                LIZIZ = numValueOf;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com360", "pubexcpar37retti", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (LIZIZ != null) {
            return r0.intValue() * 1000;
        }
        if ((exc instanceof ApiServerException) && ((ApiException) exc).getErrorCode() != 4) {
            return 0L;
        }
        long jLongValue = comment.getCommentViewHolderParam().LIZJ().get(0).longValue();
        if (comment.getCommentViewHolderParam().LIZJ().size() != 1) {
            CollectionsKt__MutableCollectionsKt.removeFirst(comment.getCommentViewHolderParam().LIZJ());
        }
        return jLongValue;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final boolean isDuringPostingAndRetryOrToast(Comment comment, Context context, Function0<Unit> function0) {
        boolean z = false;
        if (comment == null) {
            return false;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null) {
            return false;
        }
        if (CommentFeatureSettingsForPublishTips.LIZ() && C1044550dBC.LIZIZ(comment)) {
            return false;
        }
        int i = c1047170dFQ.LIZ;
        if (1 <= i && i < 4) {
            if (c1047170dFQ.LIZJ >= 0) {
                z = true;
            }
            if (i == 2 && LJI(comment)) {
                if (function0 != null) {
                    function0.invoke();
                }
            } else if (z && LJI(comment) && context != null) {
                DuxToast.showText(context, R.string.__res_0x7f112cbb);
                return z;
            }
        }
        return z;
    }
}
