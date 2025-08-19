package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046850dEu extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<CommentFeedbackStruct> {
    public final Fragment a;
    public final BulletContainerView b;
    public final CommentColorViewModel c;
    public final C1043750d9u d;
    public Aweme e;
    public Aweme f;
    public String g;
    public boolean h;
    public boolean i;
    public CommentFeedbackStruct j;
    public final C1046830dEs k;
    public final C1046820dEr l;

    public final void i2() {
        if (this.i) {
            return;
        }
        EventCenter.registerJsEventSubscriber("close", this.k);
        EventCenter.registerJsEventSubscriber("commentSurveyClick", this.l);
        this.i = true;
    }

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        EventCenter.unregisterJsEventSubscriber("close", this.k);
        EventCenter.unregisterJsEventSubscriber("commentSurveyClick", this.l);
        this.i = false;
        this.h = false;
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(CommentFeedbackStruct commentFeedbackStruct) {
        h2(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct r10) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1046850dEu.h2(com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0dEs] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dEr] */
    public C1046850dEu(Fragment fragment, final View itemView) {
        CommentColorViewModel commentColorViewModelLIZIZ;
        FragmentActivity activity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = fragment;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(activity);
        } else {
            commentColorViewModelLIZIZ = null;
        }
        this.c = commentColorViewModelLIZIZ;
        this.d = fragment != null ? C1037980d0b.LIZ(fragment) : null;
        this.k = new JsEventSubscriber() { // from class: X.0dEs
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                CommentViewDelegate commentViewDelegate;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (this.a.a == null) {
                    return;
                }
                CommentService.LIZ.getClass();
                if (!CommentServiceImpl.LLLL().LLJZ(itemView.getContext())) {
                    return;
                }
                CommentFeedbackStruct commentFeedbackStruct = this.a.j;
                if (commentFeedbackStruct != null) {
                    commentFeedbackStruct.setSubmitted(true);
                }
                C1046850dEu c1046850dEu = this.a;
                c1046850dEu.getClass();
                boolean z = C1044770dBY.LIZ;
                Fragment fragment2 = c1046850dEu.a;
                C1043750d9u c1043750d9u = c1046850dEu.d;
                if (c1043750d9u != null) {
                    commentViewDelegate = c1043750d9u.F;
                } else {
                    commentViewDelegate = null;
                }
                C1044770dBY.LJIIJ(fragment2, commentViewDelegate, 501);
                this.a.h = false;
            }
        };
        this.l = new JsEventSubscriber() { // from class: X.0dEr
            /* JADX WARN: Removed duplicated region for block: B:49:0x00fa  */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r14) {
                /*
                    Method dump skipped, instructions count: 306
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1046820dEr.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
        this.b = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zkk);
    }
}
