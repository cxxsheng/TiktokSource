package Y;

import X.C1053000dOp;
import X.C1061390dcM;
import X.C1061440dcR;
import X.C1061450dcS;
import X.C1063190dfG;
import X.C1064060dgf;
import X.C10W6;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.aiclone.CommentAiCloneSwitchViewModel$setState$1;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.AIProfileInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS49S0110000_24 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS49S0110000_24(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }

    public static final void onClick$1(ACListenerS49S0110000_24 aCListenerS49S0110000_24, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C1064060dgf.LIZLLL(((C1063190dfG) aCListenerS49S0110000_24.l0).LJIIIIZZ, aCListenerS49S0110000_24.z1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS49S0110000_24 aCListenerS49S0110000_24, DialogInterface dialogInterface, int i) throws Throwable {
        String str;
        String eventType;
        String str2;
        String formatId;
        String str3;
        final C1061390dcM c1061390dcM = (C1061390dcM) aCListenerS49S0110000_24.l0;
        final boolean z = aCListenerS49S0110000_24.z1;
        c1061390dcM.h = ((C1061440dcR) c1061390dcM.bl1()).LIZIZ;
        c1061390dcM.ll1(new CommentAiCloneSwitchViewModel$setState$1(c1061390dcM.ml1(), z, false));
        IRetrofit iRetrofit = CommentApi.LIZ;
        CommentRoot<?> commentRoot = c1061390dcM.g.d;
        String str4 = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        Single.fromObservable(((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).setAwemeAiCloneEnable(str, z ? 1 : 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1061450dcS>() { // from class: X.0dcO
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                String str5;
                Intrinsics.checkNotNullParameter(e, "e");
                C1061390dcM c1061390dcM2 = c1061390dcM;
                c1061390dcM2.ll1(new CommentAiCloneSwitchViewModel$setState$1(c1061390dcM2.ml1(), c1061390dcM.h, false));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aiClone: switch ai clone to state ");
                sb.append(z);
                sb.append(" failed, group_id: ");
                CommentRoot<?> commentRoot2 = c1061390dcM.g.d;
                if (commentRoot2 != null) {
                    str5 = commentRoot2.LIZ;
                } else {
                    str5 = null;
                }
                sb.append(str5);
                sb.append(": ");
                sb.append(e.getMessage());
                C1053000dOp.LJFF(StringBuilderCache.release(sb));
                FragmentActivity fragmentActivity = c1061390dcM.g.b;
                DuxToast.showText(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f111cfd));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C1061450dcS c1061450dcS) {
                String strLIZIZ;
                String string;
                String strLIZIZ2;
                C1061450dcS resp = c1061450dcS;
                Intrinsics.checkNotNullParameter(resp, "resp");
                Integer numLIZIZ = resp.LIZIZ();
                String str5 = null;
                if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                    boolean zLIZJ = resp.LIZJ();
                    C1039590d3C.LIZLLL(c1061390dcM.g.d, zLIZJ);
                    C1061390dcM c1061390dcM2 = c1061390dcM;
                    c1061390dcM2.ll1(new CommentAiCloneSwitchViewModel$setState$1(c1061390dcM2.ml1(), zLIZJ, false));
                    C1047690dGG c1047690dGG = c1061390dcM.g;
                    CommentRoot<?> commentRoot2 = c1047690dGG.d;
                    if (commentRoot2 != null) {
                        str5 = commentRoot2.LIZ;
                    }
                    EventBusWrapper.post(new C960250azE(str5, zLIZJ, c1047690dGG.b.hashCode()));
                    return;
                }
                C1061390dcM c1061390dcM3 = c1061390dcM;
                c1061390dcM3.ll1(new CommentAiCloneSwitchViewModel$setState$1(c1061390dcM3.ml1(), c1061390dcM.h, false));
                C1061460dcT c1061460dcTLIZ = resp.LIZ();
                if (c1061460dcTLIZ != null) {
                    strLIZIZ = c1061460dcTLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ)) {
                    C1061460dcT c1061460dcTLIZ2 = resp.LIZ();
                    if (c1061460dcTLIZ2 != null) {
                        string = c1061460dcTLIZ2.LIZIZ();
                    } else {
                        string = null;
                    }
                } else {
                    string = c1061390dcM.g.b.getString(R.string.__res_0x7f111cfd);
                }
                DuxToast.showText(c1061390dcM.g.b, string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aiClone: switch ai clone to state ");
                sb.append(z);
                sb.append(" failed: ");
                sb.append(resp.LIZIZ());
                sb.append(':');
                C1061460dcT c1061460dcTLIZ3 = resp.LIZ();
                if (c1061460dcTLIZ3 != null) {
                    strLIZIZ2 = c1061460dcTLIZ3.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                sb.append(strLIZIZ2);
                sb.append(", group_id: ");
                CommentRoot<?> commentRoot3 = c1061390dcM.g.d;
                if (commentRoot3 != null) {
                    str5 = commentRoot3.LIZ;
                }
                sb.append(str5);
                C1053000dOp.LJFF(StringBuilderCache.release(sb));
            }
        });
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoCommentPageParam videoCommentPageParam = c1061390dcM.g.h;
        if (videoCommentPageParam != null) {
            eventType = videoCommentPageParam.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        CommentRoot<?> commentRoot2 = c1061390dcM.g.d;
        if (commentRoot2 != null) {
            str2 = commentRoot2.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        AIProfileInfo aiProfileInfo = C10W6.LIZJ().getAiProfileInfo();
        if (aiProfileInfo != null) {
            formatId = aiProfileInfo.getFormatId();
        } else {
            formatId = null;
        }
        eventMapBuilderNewBuilder.appendParam("format_id", formatId);
        if (z) {
            str3 = "open";
        } else {
            str3 = "close";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_comment_ai_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.aiclone.CommentAiCloneSwitchViewModel", "com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.aiclone.CommentAiCloneSwitchViewModel", "mobSwitchAwemeCommentAiStatus", "(Z)V", "0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aiClone: click ai clone switch to state ");
        sb.append(z);
        sb.append(", group_id: ");
        CommentRoot<?> commentRoot3 = c1061390dcM.g.d;
        if (commentRoot3 != null) {
            str4 = commentRoot3.LIZ;
        }
        sb.append(str4);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }
}
