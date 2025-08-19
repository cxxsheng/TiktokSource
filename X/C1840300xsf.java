package X;

import Y.ACListenerS61S0100000_24;
import Y.ACListenerS73S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ShareAction;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePressEnterToSendSettings;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS351S0300000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840300xsf {
    public final C1840310xsg LIZ;
    public final Context LIZIZ;
    public final LifecycleOwner LIZJ;
    public final InterfaceC1838940xqT LIZLLL;
    public final SharePackage LJ;
    public final View LJFF;
    public final DuxButton LJI;
    public final EditText LJII;
    public final DuxButton LJIIIIZZ;
    public final DuxButton LJIIIZ;
    public final InterfaceC1066490dka LJIIJ;

    public final C961410b16 LIZ() {
        Editable text;
        EditText editText = this.LJII;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        return new C961410b16(String.valueOf(text));
    }

    public final void LIZIZ(String str) {
        String strLIZIZ;
        int size;
        LiveData<List<IMContact>> liveDataLIZIZ;
        List<IMContact> value;
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        SharePackage sharePackage = this.LJ;
        if (sharePackage == null || (strLIZIZ = C1841940xvJ.LIZIZ(sharePackage)) == null) {
            strLIZIZ = "";
        }
        InterfaceC1838940xqT interfaceC1838940xqT = this.LIZLLL;
        if (interfaceC1838940xqT != null && (liveDataLIZIZ = interfaceC1838940xqT.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
            size = value.size();
        } else {
            size = 0;
        }
        c1847680y4Z.LIZLLL(4, strLIZIZ, str, size, null);
    }

    public final void LJ(boolean z) {
        Editable text;
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePostscriptPanel showOrHide show = ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            ViewGroup viewGroup = this.LIZ.LIZJ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            this.LJFF.setVisibility(0);
            return;
        }
        EditText editText = this.LJII;
        if (editText != null && (text = editText.getText()) != null) {
            text.clear();
        }
        ViewGroup viewGroup2 = this.LIZ.LIZJ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        this.LJFF.setVisibility(8);
    }

    public C1840300xsf(C1840310xsg panelParams) {
        DmtEditText dmtEditText;
        MutableLiveData mutableLiveDataLIZJ;
        String string;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.LIZ = panelParams;
        Context context = panelParams.LIZ;
        this.LIZIZ = context;
        LifecycleOwner lifecycleOwner = panelParams.LIZIZ;
        this.LIZJ = lifecycleOwner;
        InterfaceC1838940xqT interfaceC1838940xqT = panelParams.LJ;
        this.LIZLLL = interfaceC1838940xqT;
        SharePackage sharePackage = panelParams.LIZLLL;
        this.LJ = sharePackage;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d33c6, panelParams.LIZJ);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJFF = viewInflate;
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.send);
        this.LJI = duxButton;
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hek);
        this.LJII = editText;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fn);
        DuxButton duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x3n);
        this.LJIIIIZZ = duxButton2;
        DuxButton duxButton3 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x3m);
        this.LJIIIZ = duxButton3;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zd_);
        C1846690y2y c1846690y2y = C1846690y2y.LIZIZ;
        InterfaceC1066490dka interfaceC1066490dkaLJIIL = c1846690y2y.LJIIL();
        this.LJIIJ = interfaceC1066490dkaLJIIL;
        if (editText != null) {
            Context context2 = editText.getContext();
            editText.setHint(ImSharePanelTextConfigExp.LIZIZ((context2 == null || (string = context2.getString(R.string.__res_0x7f1180ef)) == null) ? "" : string, ImSharePanelTextConfigExp.LIZ().LJ()));
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0xsj
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (!((Boolean) ImSharePressEnterToSendSettings.LIZ.getValue()).booleanValue()) {
                        return false;
                    }
                    if (i != 6 && i != 4 && (keyEvent == null || keyEvent.getKeyCode() != 66)) {
                        return false;
                    }
                    DuxButton duxButton4 = this.a.LJI;
                    if (duxButton4 != null) {
                        duxButton4.performClick();
                    }
                    KeyboardUtils.dismissKeyboard(this.a.LJFF);
                    return true;
                }
            });
        }
        if (editText instanceof DmtEditText) {
            dmtEditText = (DmtEditText) editText;
        } else {
            dmtEditText = null;
        }
        interfaceC1066490dkaLJIIL.LIZIZ(dmtEditText);
        PlatformAbility.LIZIZ.getShare().setSharePanelImage(remoteImageView, sharePackage);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS73S0100000_36(this, 59));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS61S0100000_24(this, 100));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS73S0100000_36(this, 60));
        InterfaceC1070230dqc interfaceC1070230dqcLIZJ = c1846690y2y.LIZJ("SharePostscriptPanel", (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hfh), sharePackage, Boolean.TRUE, Boolean.TRUE);
        if (interfaceC1070230dqcLIZJ != null && lifecycleOwner != null && interfaceC1838940xqT != null && (mutableLiveDataLIZJ = interfaceC1838940xqT.LIZJ()) != null) {
            mutableLiveDataLIZJ.observe(lifecycleOwner, new C509630Jry(new ALambdaS920S0100000_36(interfaceC1070230dqcLIZJ, 429)));
        }
        LJ(false);
        if (lifecycleOwner != null && interfaceC1838940xqT != null) {
            MutableLiveData mutableLiveDataLIZJ2 = interfaceC1838940xqT.LIZJ();
            if (mutableLiveDataLIZJ2 != null) {
                mutableLiveDataLIZJ2.observe(lifecycleOwner, new C509630Jry(new ALambdaS896S0100000_12(this, 470)));
            }
            LiveData<List<IMContact>> liveDataLIZIZ = interfaceC1838940xqT.LIZIZ();
            if (liveDataLIZIZ != null) {
                liveDataLIZIZ.observe(lifecycleOwner, new C509630Jry(new ALambdaS908S0100000_24(this, 525)));
            }
            LiveData<C961410b16> liveDataLIZ = interfaceC1838940xqT.LIZ();
            if (liveDataLIZ != null) {
                liveDataLIZ.observe(lifecycleOwner, new C509630Jry(new ALambdaS920S0100000_36(this, 430)));
            }
        }
    }

    public final void LIZJ(String str, boolean z) {
        List<IMContact> value;
        LiveData<List<IMContact>> liveDataLIZIZ;
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        SharePackage sharePackage = this.LJ;
        InterfaceC1838940xqT interfaceC1838940xqT = this.LIZLLL;
        if (interfaceC1838940xqT != null && (liveDataLIZIZ = interfaceC1838940xqT.LIZIZ()) != null) {
            value = liveDataLIZIZ.getValue();
        } else {
            value = null;
        }
        c1847680y4Z.LIZ(z, 4, sharePackage, str, null, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(List list, boolean z) {
        String string;
        Activity topActivity;
        Editable text;
        SharePackage sharePackage;
        Bundle extras;
        Bundle extras2;
        Editable text2;
        SharePackage sharePackage2;
        Bundle extras3;
        if (z && IMShareVideoSuccessMobFixExp.LIZ() && (sharePackage2 = this.LJ) != null && (extras3 = sharePackage2.getExtras()) != null) {
            FragmentBundleDataDelegateKt.put(extras3, "click_from", "create_group");
        }
        this.LJIIJ.LIZ(this.LJ);
        C1842350xvy c1842350xvy = new C1842350xvy();
        c1842350xvy.LIZJ = this.LJ;
        c1842350xvy.LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        EditText editText = this.LJII;
        String string2 = null;
        if (editText != null && (text2 = editText.getText()) != null) {
            string2 = text2.toString();
        }
        c1842350xvy.LJ = string2;
        c1842350xvy.LJFF = this.LIZ.LJFF;
        Pair[] pairArr = new Pair[1];
        SharePackage sharePackage3 = this.LJ;
        if (sharePackage3 == null || (extras2 = sharePackage3.getExtras()) == null || (string = extras2.getString("enter_method")) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("enter_method", string);
        c1842350xvy.LJI = MapsKt__MapsKt.mutableMapOf(pairArr);
        EditText editText2 = this.LJII;
        if (editText2 != null && (text = editText2.getText()) != null && text.length() != 0 && (sharePackage = this.LJ) != null && (extras = sharePackage.getExtras()) != null) {
            extras.putBoolean("key_enable_fake_image_with_message", true);
        }
        if (!z) {
            if (this.LIZ.LJIIJ) {
                topActivity = ActivityStack.getPreviousActivity();
            } else {
                topActivity = ActivityStack.getTopActivity();
            }
            if (topActivity != null) {
                c1842350xvy.LJIIIIZZ = new FloatingTipsParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()), null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 62);
            }
        }
        ShareParams shareParamsLIZ = c1842350xvy.LIZ();
        Context context = this.LIZIZ;
        if (context != null) {
            ShareAction.LIZIZ(context, shareParamsLIZ, new ALambdaS351S0300000_36(shareParamsLIZ, (ShareParams) this, (C1840300xsf) list, (List<? extends IMContact>) 8));
        }
    }
}
