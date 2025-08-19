package X;

import Y.ACListenerS66S0100000_29;
import Y.ACListenerS67S0100000_30;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.0mqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1416260mqj extends C04YA {
    public static final /* synthetic */ int k = 0;
    public EditText c;
    public EditText d;
    public View e;
    public LiveLoadingDialog f;
    public String g;
    public String h;
    public String j;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/core/verify/fragment/CommonVerifyFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommonVerifyFragment";
    }

    public final void uV() {
        boolean z;
        View view = this.e;
        if (!TextUtils.isEmpty(this.d.getText().toString()) && !TextUtils.isEmpty(this.c.getText().toString())) {
            z = true;
        } else {
            z = false;
        }
        view.setEnabled(z);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.g = getArguments().getString("KEY_REQUEST_PAGE");
            this.h = getArguments().getString("popup_source");
            this.j = getArguments().getString("enter_from");
        }
    }

    public static void vV(C1416260mqj c1416260mqj, Throwable th) {
        LiveLoadingDialog liveLoadingDialog = c1416260mqj.f;
        if (liveLoadingDialog != null && liveLoadingDialog.isShowing()) {
            c1416260mqj.f.dismiss();
        }
        HashMap map = new HashMap();
        map.put("request_page", c1416260mqj.g);
        map.put("popup_source", c1416260mqj.h);
        if (th instanceof ApiServerException) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode == 20072) {
                map.put("fail_reason", "already certified");
            } else if (errorCode == 20087) {
                map.put("fail_reason", "invalid id card");
            } else if (errorCode == 20088) {
                map.put("fail_reason", "mismatching");
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_name_certification_fail_show", map, C274780Aj3.class, Room.class);
        if (th instanceof ApiException) {
            if (((ApiException) th).getErrorCode() == 20048) {
                HashMap map2 = new HashMap();
                map2.put("request_page", c1416260mqj.g);
                map2.put("popup_source", c1416260mqj.h);
                map2.put("result", "juveniles");
                C2359291HGy.LIZLLL().sendLog("livesdk_user_identification_result", map2, C274780Aj3.class, Room.class);
                if (c1416260mqj.getActivity() != null) {
                    Intent intent = new Intent();
                    intent.putExtra("key_verify_result", 2);
                    c1416260mqj.getActivity().setResult(0, intent);
                    c1416260mqj.getActivity().finish();
                    return;
                }
                return;
            }
            ExceptionUtils.handleException(c1416260mqj.getContext(), th);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bb6, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.back_btn), new ACListenerS66S0100000_29(this, 75));
        this.c = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dzs);
        this.d = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dzm);
        this.c.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0mqk
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.uV();
            }
        });
        this.d.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0mql
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.uV();
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dz5);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS67S0100000_30(this, 62));
        HashMap map = new HashMap();
        map.put("request_page", this.g);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_name_certification_page_show", map, C274780Aj3.class, Room.class);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
