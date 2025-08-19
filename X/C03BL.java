package X;

import com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType;
import com.ss.android.ugc.aweme.setting.services.DefaultSettingPageFlavorService;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.03BL, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03BL extends C03BM {
    public final String LIZIZ = SettingSearchRootSectionType.ABOUT.getValue();

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        CallScope callScope = new CallScope();
        if (DefaultSettingPageFlavorService.LJIIJ().isCurrentAppCallOnAdapted()) {
            callScope.getCallResult().value = C2252361Cz1.LIZIZ.LJ();
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }
}
