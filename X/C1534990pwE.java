package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.views.popup.RiflePopupFragment;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPopupConfig;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0pwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534990pwE extends BaseBulletService implements IPopUpService {
    public static final ConcurrentHashMap<String, Pair<RifleContainerView, RifleLoaderBuilder>> b = new ConcurrentHashMap<>();
    public final IPopupConfig a = null;

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final IPopupConfig getPopupConfig() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final List<AbsPopupFragment> getPopupStack() {
        PopUpService.Companion.getClass();
        return C1535000pwF.LIZLLL();
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final boolean dismiss(String str) {
        PopUpService.Companion.getClass();
        AbsPopupFragment absPopupFragmentLIZIZ = C1535000pwF.LIZIZ(str);
        if (absPopupFragmentLIZIZ == null && (absPopupFragmentLIZIZ = C1535000pwF.LIZJ(str)) == null) {
            return false;
        }
        absPopupFragmentLIZIZ.dismissAllowingStateLoss();
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final boolean adjustHeight(int i, boolean z, boolean z2) {
        if (getPopupStack().isEmpty()) {
            return false;
        }
        return getPopupStack().get(CollectionsKt__CollectionsKt.getLastIndex(getPopupStack())).adjustHeight(i, z, z2);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    public final boolean show(Context context, Uri uri, UIShowConfig uIShowConfig) {
        Pair<RifleContainerView, RifleLoaderBuilder> pair;
        Object obj;
        AbsPopupFragment absPopupFragment;
        InterfaceC605402Hp<String, Object> monitorInfo;
        IBulletUILifecycleListener iBulletUILifecycleListener = null;
        if (!(context instanceof FragmentActivity)) {
            context = null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity != null) {
            PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("Rifle", uri, uIShowConfig.getBundle(), fragmentActivity);
            String sessionId = popupFragmentConfig.getSessionId();
            if (sessionId != null && (monitorInfo = ServiceCenter.Companion.instance().getMonitorInfo(sessionId)) != null) {
                monitorInfo.putStringIfAbsent("view_type", "popup");
            }
            String string = uIShowConfig.getBundle().getString("popup_rifle_container_view_hash");
            if (string != null && (pair = b.get(string)) != null) {
                try {
                    C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                    IBulletUILifecycleListener lifecycleListener = uIShowConfig.getLifecycleListener();
                    c1540170q4a.getClass();
                    AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, lifecycleListener, RiflePopupFragment.class);
                    if (!(absPopupFragmentLIZ instanceof RiflePopupFragment)) {
                        absPopupFragment = null;
                    } else {
                        absPopupFragment = absPopupFragmentLIZ;
                    }
                    RiflePopupFragment riflePopupFragment = (RiflePopupFragment) absPopupFragment;
                    if (riflePopupFragment != null) {
                        riflePopupFragment.init(pair.getFirst(), pair.getSecond());
                    }
                    IBulletUILifecycleListener lifecycleListener2 = uIShowConfig.getLifecycleListener();
                    if (lifecycleListener2 instanceof AbstractC1080320e6t) {
                        iBulletUILifecycleListener = lifecycleListener2;
                    }
                    AbstractC1080320e6t abstractC1080320e6t = (AbstractC1080320e6t) iBulletUILifecycleListener;
                    if (abstractC1080320e6t != null) {
                        absPopupFragmentLIZ.addPopupDragCallback(abstractC1080320e6t.LIZ());
                    }
                    PopUpService.Companion.getClass();
                    C1535000pwF.LIZ(absPopupFragmentLIZ);
                    absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
                    Result.m1866constructorimpl(absPopupFragmentLIZ);
                    obj = absPopupFragmentLIZ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.vie3.po.RiflePopUpService", "s", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                return Result.m1873isSuccessimpl(obj);
            }
            return false;
        }
        return false;
    }
}
