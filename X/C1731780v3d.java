package X;

import Y.ATListenerS640S0100000_34;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731780v3d extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int k = 0;
    public final Fragment a;
    public Message b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final FrescoLoadParams h2() {
        return (FrescoLoadParams) this.j.getValue();
    }

    public final View i2() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final TextView j2() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final ChatContentViewModel k2() {
        return (ChatContentViewModel) this.c.getValue();
    }

    public static boolean l2(Message message) {
        if (!message.isDeleted() && !message.isRecalled() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && C1754270vdu.LIZIZ().LJJJJI(message)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1731780v3d(Fragment fragment, final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 789));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 785));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 787));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 786));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, LivePhotoEditExperiments.DEFAULT));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 784));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 501));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 486));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS640S0100000_34(new GestureDetector(itemView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0v3c
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLongPress(e);
            }

            /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onSingleTapUp(android.view.MotionEvent r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    X.0v3d r7 = r8.a
                    android.view.View r6 = r2
                    r7.getClass()
                    boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r6)
                    if (r0 != 0) goto L9e
                    com.bytedance.im.core.model.Message r4 = r7.b
                    if (r4 == 0) goto L9e
                    int r1 = r4.getMsgType()
                    r0 = 2
                    if (r1 == r0) goto Lce
                    r0 = 27
                    if (r1 == r0) goto Lce
                    r0 = 30
                    if (r1 == r0) goto Lca
                    r0 = 141(0x8d, float:1.98E-43)
                    if (r1 == r0) goto Lce
                    r0 = 153(0x99, float:2.14E-43)
                    if (r1 == r0) goto Lce
                    java.lang.String r5 = "share_video"
                L2f:
                    java.lang.String r3 = r4.getConversationId()
                    java.lang.String r0 = "getConversationId(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                    com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel r0 = r7.k2()
                    java.lang.String r2 = ""
                    if (r0 == 0) goto L44
                    java.lang.String r1 = r0.y
                    if (r1 != 0) goto L45
                L44:
                    r1 = r2
                L45:
                    com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel r0 = r7.k2()
                    if (r0 == 0) goto L50
                    java.lang.String r0 = r0.z
                    if (r0 == 0) goto L50
                    r2 = r0
                L50:
                    java.lang.String r0 = "chat_content"
                    X.C552400Lel.LIZ(r3, r0, r5, r1, r2)
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment.LIZ()
                    java.lang.String r5 = "chat_setting"
                    if (r0 == 0) goto Lc4
                    X.0FcQ r0 = new X.0FcQ
                    r0.<init>(r4, r5)
                    r0.report()
                L65:
                    X.0uQb r2 = new X.0uQb
                    r1 = 0
                    java.lang.String r0 = "history"
                    r2.<init>(r4, r0, r1)
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r2)
                    boolean r0 = r4.isDeleted()
                    r3 = 12
                    r2 = 0
                    if (r0 != 0) goto Lad
                    boolean r0 = r4.isRecalled()
                    if (r0 != 0) goto Lad
                    boolean r0 = X.C1731290v2q.LJIIL(r4)
                    if (r0 != 0) goto La0
                    boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r4)
                    if (r0 != 0) goto La0
                    com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel r2 = r7.k2()
                    if (r2 == 0) goto L9e
                    android.os.Bundle r1 = new android.os.Bundle
                    r1.<init>()
                    java.lang.String r0 = "chat_enter_from"
                    r1.putString(r0, r5)
                    r2.al1(r6, r4, r1)
                L9e:
                    r0 = 1
                    return r0
                La0:
                    android.view.View r0 = r7.itemView
                    android.content.Context r1 = r0.getContext()
                    r0 = 2131835884(0x7f113bec, float:1.930492E38)
                    X.C1745020vOz.LJII(r1, r0, r2, r3)
                    goto L9e
                Lad:
                    android.view.View r0 = r7.itemView
                    android.content.Context r1 = r0.getContext()
                    boolean r0 = r4.isDeleted()
                    if (r0 == 0) goto Lc0
                    r0 = 2131838079(0x7f11447f, float:1.9309371E38)
                Lbc:
                    X.C1745020vOz.LJII(r1, r0, r2, r3)
                    goto L9e
                Lc0:
                    r0 = 2131838089(0x7f114489, float:1.9309391E38)
                    goto Lbc
                Lc4:
                    java.lang.String r0 = "detail_page"
                    com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger.LJIIIIZZ(r4, r0)
                    goto L65
                Lca:
                    java.lang.String r5 = "video"
                    goto L2f
                Lce:
                    java.lang.String r5 = "pic"
                    goto L2f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1731770v3c.onSingleTapUp(android.view.MotionEvent):boolean");
            }
        }), 21));
    }
}
