package X;

import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.SelelctCityModel;
import com.ss.android.ugc.aweme.profile.ui.WheelPicker;
import java.util.List;

/* renamed from: X.0X5Z, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5Z extends PopupWindow implements InterfaceC847150X5a, InterfaceC432950Gra, InterfaceC1571210qse {
    public TextView a;
    public final Activity b;
    public WheelPicker c;
    public WheelPicker d;
    public final C432940GrZ e;
    public String f;
    public int g;
    public InterfaceC433380GsH h;

    @Override // X.InterfaceC432950Gra
    public final void rr() {
    }

    @Override // X.InterfaceC1571210qse
    public final void show() {
        if (!NetworkUtils.isNetworkAvailable(this.b)) {
            Activity activity = this.b;
            DmtToast.makeNegativeToast(activity, activity.getResources().getString(R.string.__res_0x7f116154)).show();
            return;
        }
        Activity activity2 = this.b;
        if (activity2 != null && !activity2.isFinishing() && !isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.b.getWindow()), 80, 0, 0);
        }
    }

    @Override // X.InterfaceC1571210qse
    public final void LIZ(InterfaceC433380GsH interfaceC433380GsH) {
        this.h = interfaceC433380GsH;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0GrZ, X.1CmQ] */
    public C0X5Z(Activity activity) {
        super(activity);
        this.b = activity;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        View viewInflate = ((LayoutInflater) appContextManager.getApplicationContext().getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d2b97, (ViewGroup) null);
        ?? r3 = new C2244551CmQ<SelelctCityModel, InterfaceC432950Gra>() { // from class: X.0GrZ
            {
                bindModel(new SelelctCityModel());
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    ((InterfaceC432950Gra) k).B80(((SelelctCityModel) t2).LJIILL(), ((SelelctCityModel) this.mModel).LJIILIIL(0));
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                K k = this.mView;
                if (k != 0) {
                    ((InterfaceC432950Gra) k).rr();
                }
            }
        };
        this.e = r3;
        setContentView(viewInflate);
        setWidth(UIUtils.getScreenWidth(appContextManager.getApplicationContext()));
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.Transparent)));
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(R.style.__res_0x7f120a64);
        update();
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_ok);
        WheelPicker wheelPicker = (WheelPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qfp);
        this.c = wheelPicker;
        wheelPicker.setOnItemSelectedListener(this);
        WheelPicker wheelPicker2 = (WheelPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qfq);
        this.d = wheelPicker2;
        wheelPicker2.setOnItemSelectedListener(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS46S0100000_9(this, 14));
        r3.LJJ(this);
        r3.sendRequest(new Object[0]);
    }

    @Override // X.InterfaceC432950Gra
    public final void B80(List<String> list, List<String> list2) {
        WheelPicker wheelPicker = this.c;
        if (wheelPicker != null && this.d != null && list != null && list2 != null) {
            wheelPicker.setData(list);
            this.d.setData(list2);
        }
    }
}
