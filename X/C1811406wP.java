package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1811406wP implements C078W {
    public final DataCenter a;
    public RoomContext b;
    public View c;
    public HSImageView d;
    public DraweeController e;
    public boolean f;
    public boolean g;
    public long h;
    public final C1811606wR i = new InterfaceC1940407c7() { // from class: X.06wR
        @Override // X.InterfaceC1940407c7
        public final boolean LIZJ() {
            return false;
        }

        @Override // X.InterfaceC1940407c7
        public final ToolbarButton LIZIZ() {
            return ToolbarButton.VR_MODE;
        }

        @Override // X.InterfaceC1940407c7
        public final AbstractC1938307bm getInfo() {
            return C1813606wl.LIZIZ;
        }

        @Override // X.InterfaceC1940407c7
        public final boolean LIZ(long j) {
            View view;
            Animatable animatable;
            this.LIZ.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLIZ = C1813406wj.LIZ.getValue().LIZ();
            C1811406wP c1811406wP = this.LIZ;
            if (jCurrentTimeMillis - c1811406wP.h < iLIZ - 100) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("return time=");
                sb.append(jCurrentTimeMillis - this.LIZ.h);
                sb.append(",interval=");
                sb.append(iLIZ);
                String info = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(info, "info");
                return false;
            }
            c1811406wP.h = jCurrentTimeMillis;
            HSImageView hSImageView = c1811406wP.d;
            if (hSImageView == null) {
                return true;
            }
            hSImageView.setVisibility(0);
            DraweeController draweeController = this.LIZ.e;
            if (draweeController != null && (animatable = draweeController.getAnimatable()) != null) {
                animatable.start();
            }
            C1811406wP c1811406wP2 = this.LIZ;
            if (c1811406wP2.f && (view = c1811406wP2.c) != null) {
                view.setVisibility(8);
            }
            this.LIZ.g = true;
            return true;
        }
    };

    @Override // X.C078W
    public /* bridge */ /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public /* bridge */ /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public /* bridge */ /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06wR] */
    public C1811406wP(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    @Override // X.C078W
    public void LLLLLLIL(View view, DataCenter dataCenter) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
        if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(dataCenter, false)))) {
            C1808706vy.LIZ(this.c);
            C1808706vy.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42w_res_0x7f0ac933));
            View view3 = this.c;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.__res_0x7f086c18);
            }
            if (C07NY.LIZ.getValue().booleanValue() && (view2 = this.c) != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f0843a9);
            }
        }
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw3);
    }
}
