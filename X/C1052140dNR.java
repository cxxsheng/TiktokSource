package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchLikeCancelMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchLikeMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0dNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052140dNR extends C0Y2V<C0YCE> {
    public TextView c;
    public ImageView d;
    public InterfaceC1052130dNQ e;
    public SearchTouchDelegate f;

    @Override // X.C0Y2V
    public final void U() {
        this.c = (TextView) getQuery().find(R.id._2ks_res_0x7f0ab9be).viewNullable();
        this.d = (ImageView) getQuery().find(R.id.m8i).viewNullable();
        this.f = new SearchTouchDelegate();
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        V((C0YCE) qModel, false);
    }

    public final void W(final C0YCE c0yce) {
        C0YQ7 c0yq7;
        final Comment commentLIZ;
        boolean z;
        final int i;
        ItemMobParam itemMobParam;
        Map<String, Object> dcmExtra;
        String uid;
        Comment commentLIZ2;
        User user;
        Map<String, Object> dcmExtra2;
        String uid2;
        Comment commentLIZ3;
        User user2;
        FragmentActivity fragmentActivity;
        String str;
        Comment commentLIZ4;
        DcmInfo dcmInfo;
        Object obj;
        Map map;
        String jSONString;
        String jSONString2;
        Object obj2;
        Object obj3;
        int i2;
        String str2;
        if (c0yce != null && (c0yq7 = c0yce.a) != null && (commentLIZ = c0yq7.LIZ()) != null) {
            Context context = getView().getContext();
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
                return;
            }
            if (DiggNotCheckLoginExperiment.LJ()) {
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111618);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                c0vss.LIZ.putString("group_id", commentLIZ.getCid());
                ItemMobParam itemMobParam2 = c0yce.c;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIILLIIL;
                } else {
                    str2 = null;
                }
                c0vss.LIZ.putString("log_pb", str2);
                AccountProxyService.showLogin(context, "search_discussion", "click_like", c0vss.LIZ);
                return;
            }
            if (commentLIZ.getUserDigged() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            if (this.e == null) {
                CommentService.LIZ.getClass();
                this.e = CommentServiceImpl.LLLL().LLLILZLLLI();
            }
            InterfaceC1052130dNQ interfaceC1052130dNQ = this.e;
            if (interfaceC1052130dNQ != null) {
                interfaceC1052130dNQ.LJJ(new InterfaceC1050370dKa() { // from class: X.0d6G
                    @Override // X.InterfaceC1050370dKa
                    public final void p6(Exception exc, String str3) {
                    }

                    @Override // X.InterfaceC1050370dKa
                    public final void yz(CommentDiggResponse commentDiggResponse) {
                        String str3;
                        if (i == 1) {
                            commentLIZ.setUserDigged(1);
                            Comment comment = commentLIZ;
                            comment.setDiggCount(comment.getDiggCount() + 1);
                        } else {
                            commentLIZ.setUserDigged(0);
                            Comment comment2 = commentLIZ;
                            comment2.setDiggCount(comment2.getDiggCount() - 1);
                            comment2.setDiggCount(RangesKt___RangesKt.coerceAtLeast(comment2.getDiggCount(), 0));
                        }
                        this.V(c0yce, true);
                        EventBusWrapper.post(new C1051100dLl(2, new Object[]{commentLIZ.getAwemeId(), new CommentEventDiggParam(commentLIZ.getCid(), commentLIZ.getDiggCount(), commentLIZ.getUserDigged())}));
                        C1052140dNR c1052140dNR = this;
                        Comment comment3 = commentLIZ;
                        c1052140dNR.getClass();
                        if (comment3.getUserDigged() == 1) {
                            str3 = "comment_digg";
                        } else {
                            str3 = "comment_digg_cancel";
                        }
                        HashMap map2 = new HashMap();
                        map2.put("cid", comment3.getCid());
                        map2.put("is_digged", Integer.valueOf(comment3.getUserDigged()));
                        EventBusWrapper.post(new C889680YoV(comment3.getAwemeId(), str3, "search_discussion", new JSONObject(map2)));
                    }
                });
            }
            if (c0yce != null) {
                ItemMobParam itemMobParam3 = c0yce.c;
                if (itemMobParam3 != null) {
                    str = itemMobParam3.LJII;
                } else {
                    str = null;
                    if (c0yce != null) {
                    }
                }
                C0YQ7 c0yq72 = c0yce.a;
                if (c0yq72 != null && (commentLIZ4 = c0yq72.LIZ()) != null) {
                    WeakHashMap<Fragment, Observer<AwemeCommentCount>> weakHashMap = CommentJumpUtils.LIZ;
                    CommentRoot<?> commentRootLIZIZ = CommentJumpUtils.LIZIZ(getView(), commentLIZ4);
                    InterfaceC1052130dNQ interfaceC1052130dNQ2 = this.e;
                    if (interfaceC1052130dNQ2 != null) {
                        C1041440d6B c1041440d6B = new C1041440d6B();
                        c1041440d6B.LIZIZ = commentLIZ4.getCid();
                        c1041440d6B.LIZLLL = commentLIZ4.getAwemeId();
                        c1041440d6B.LJFF = String.valueOf(i);
                        c1041440d6B.LIZ = str;
                        c1041440d6B.LJII = 0;
                        if (commentLIZ4.getCommentType() == 2) {
                            i2 = 3;
                        } else {
                            i2 = 1;
                        }
                        c1041440d6B.LJIIIIZZ = i2;
                        c1041440d6B.LJ = commentRootLIZIZ;
                        interfaceC1052130dNQ2.LJIJ(new C1050350dKY(c1041440d6B));
                    }
                    Aweme aweme = new Aweme();
                    aweme.setAid(commentLIZ4.getAwemeId());
                    aweme.setAuthor(commentLIZ4.getUser());
                    aweme.setCreateTime(commentLIZ4.getCreateTime());
                    aweme.setDesc(commentLIZ4.getText());
                    aweme.setTextExtra(commentLIZ4.getTextExtra());
                    aweme.setUserDigg(commentLIZ4.getUserDigged());
                    AwemeStatistics awemeStatistics = new AwemeStatistics();
                    awemeStatistics.setDiggCount(commentLIZ4.getDiggCount());
                    aweme.setStatistics(awemeStatistics);
                    HashMap<String, Object> map2 = new HashMap<>();
                    ItemMobParam itemMobParam4 = c0yce.c;
                    if (itemMobParam4 != null && (dcmInfo = itemMobParam4.LJJZZIII) != null) {
                        String str3 = itemMobParam4.LJJLJLI;
                        if (str3 != null) {
                            map2.put("btm", str3);
                        }
                        String str4 = itemMobParam4.LJII;
                        if (str4 != null) {
                            map2.put("enter_from", str4);
                        }
                        Map<String, Object> dcmExtra3 = dcmInfo.getDcmExtra();
                        Map<String, Object> dcmExtra4 = dcmInfo.getDcmExtra();
                        if (dcmExtra4 != null) {
                            obj = dcmExtra4.get("hotspot_params");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Map) {
                            map = (Map) obj;
                        } else {
                            map = null;
                        }
                        if (map != null && (obj3 = map.get("trending_topic")) != null && dcmExtra3 != null) {
                            dcmExtra3.put("trending_topic", obj3);
                        }
                        Map<String, Object> dcmExtra5 = dcmInfo.getDcmExtra();
                        if (dcmExtra5 != null && (obj2 = dcmExtra5.get(MiPushMessage.KEY_TOPIC)) != null) {
                            map2.put(MiPushMessage.KEY_TOPIC, obj2);
                        }
                        if (obj != null && (jSONString2 = FormatExtensionKtKt.toJSONString(obj)) != null) {
                            map2.put("hotspot_params", jSONString2);
                        }
                        if (dcmExtra3 != null && (jSONString = FormatExtensionKtKt.toJSONString(dcmExtra3)) != null) {
                            map2.put("search_params", jSONString);
                        }
                    }
                    if (i == 1) {
                        FollowStatisticsServiceImpl.LJJI().LIZ(aweme, commentLIZ4, str, 0, map2);
                    } else {
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any?>");
                        commentServiceLLLL.LJJJJZ(str, commentRootLIZIZ, commentLIZ4, map2);
                    }
                }
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJZL(fragmentActivity, commentLIZ, z);
            }
            if (c0yce != null && (itemMobParam = c0yce.c) != null) {
                DcmInfo dcmInfo2 = itemMobParam.LJJZZIII;
                if (i == 1) {
                    SearchLikeMobEvent searchLikeMobEvent = new SearchLikeMobEvent(itemMobParam);
                    MobUtilsKt.LIZ(searchLikeMobEvent, itemMobParam);
                    searchLikeMobEvent.LJJIJ(dcmInfo2, false);
                    if (dcmInfo2 != null) {
                        dcmExtra2 = dcmInfo2.getDcmExtra();
                    } else {
                        dcmExtra2 = null;
                    }
                    searchLikeMobEvent.LJL(dcmExtra2);
                    C0YQ7 c0yq73 = c0yce.a;
                    if (c0yq73 != null && (commentLIZ3 = c0yq73.LIZ()) != null && (user2 = commentLIZ3.getUser()) != null) {
                        uid2 = user2.getUid();
                    } else {
                        uid2 = null;
                    }
                    searchLikeMobEvent.LJJI("to_user_id", uid2);
                    searchLikeMobEvent.post();
                    return;
                }
                SearchLikeCancelMobEvent searchLikeCancelMobEvent = new SearchLikeCancelMobEvent(itemMobParam);
                MobUtilsKt.LIZ(searchLikeCancelMobEvent, itemMobParam);
                searchLikeCancelMobEvent.LJJIJ(dcmInfo2, false);
                if (dcmInfo2 != null) {
                    dcmExtra = dcmInfo2.getDcmExtra();
                } else {
                    dcmExtra = null;
                }
                searchLikeCancelMobEvent.LJL(dcmExtra);
                C0YQ7 c0yq74 = c0yce.a;
                if (c0yq74 != null && (commentLIZ2 = c0yq74.LIZ()) != null && (user = commentLIZ2.getUser()) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                searchLikeCancelMobEvent.LJJI("to_user_id", uid);
                searchLikeCancelMobEvent.post();
            }
        }
    }

    public final void V(C0YCE c0yce, boolean z) {
        C0YQ7 c0yq7;
        final ImageView imageView;
        int diggCount;
        Comment commentLIZ = null;
        if (c0yce != null) {
            c0yq7 = c0yce.a;
        } else {
            c0yq7 = null;
        }
        TextView textView = this.c;
        if (textView == null || (imageView = this.d) == null) {
            return;
        }
        if (c0yq7 != null) {
            commentLIZ = c0yq7.LIZ();
        }
        if (commentLIZ != null) {
            diggCount = commentLIZ.getDiggCount();
        } else {
            diggCount = 0;
        }
        if (commentLIZ == null) {
            textView.setVisibility(8);
            imageView.setVisibility(8);
            return;
        }
        if (diggCount <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(diggCount)));
            textView.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(12.0f, UGCMonitor.EVENT_COMMENT));
        }
        boolean zIsUserDigged = commentLIZ.isUserDigged();
        imageView.setSelected(zIsUserDigged);
        imageView.setVisibility(0);
        if (z) {
            imageView.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
            }).start();
        }
        Context context = getView().getContext();
        if (zIsUserDigged) {
            Intrinsics.checkNotNull(context);
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f082cfd, R.color.__res_0x7f060156, CommentColorMode.MODE_LIGHT_OR_DARK));
        } else {
            Intrinsics.checkNotNull(context);
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f082d02, R.color.__res_0x7f060198, CommentColorMode.MODE_LIGHT_OR_DARK));
        }
        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0XlV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                SearchTouchDelegate searchTouchDelegate = this.a.f;
                if (searchTouchDelegate != null) {
                    SearchTouchDelegate.LIZJ(searchTouchDelegate, imageView, iRoundToInt, iRoundToInt, null, "digg", 8);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(this, c0yce, 1255));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, c0yce, 1256));
    }
}
