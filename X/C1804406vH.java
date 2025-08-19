package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* renamed from: X.06vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1804406vH implements C078W, Observer<KVData> {
    public Room a;
    public boolean b = true;
    public boolean c;
    public View d;
    public DataCenter e;
    public final boolean f;
    public View g;
    public TextView h;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8 A[PHI: r3
      0x00e8: PHI (r3v2 boolean) = (r3v1 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:57:0x00e5, B:37:0x009f, B:39:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean showRedDot() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1804406vH.showRedDot():boolean");
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public C1804406vH(boolean z) {
        this.f = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1804406vH.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
        View view;
        if (!this.f && (abstractC1128204Mr instanceof C078Z) && (view = this.d) != null) {
            view.setVisibility(((C078Z) abstractC1128204Mr).LIZ);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        this.e.removeObserver(this);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        TextView textView;
        this.e = dataCenter;
        this.a = (Room) dataCenter.get("data_room");
        DataCenter dataCenter2 = this.e;
        Boolean bool = Boolean.FALSE;
        this.c = ((Boolean) dataCenter2.get("data_is_anchor", (String) bool)).booleanValue();
        this.b = ((Boolean) this.e.get("data_is_portrait")).booleanValue();
        this.d = view;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        boolean zBooleanValue = ((Boolean) this.e.get("data_is_anchor", (String) bool)).booleanValue();
        if (!this.f) {
            this.d.setVisibility(8);
            this.e.observe("data_user_in_room", this);
        } else if (!zBooleanValue) {
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f119038);
            }
        } else if (C1770106pk.LIZ.getValue().booleanValue() && (textView = this.h) != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b123));
        }
        View view2 = this.g;
        if (view2 != null && this.f) {
            if (this.b) {
                if (zBooleanValue) {
                    view2.setBackgroundResource(R.drawable.__res_0x7f086b6c);
                    return;
                } else {
                    view2.setBackgroundResource(R.drawable.__res_0x7f086b6a);
                    return;
                }
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f086b6d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1804406vH r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1804406vH.LIZ(X.06vH, android.view.View):void");
    }
}
