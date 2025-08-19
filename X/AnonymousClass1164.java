package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyService;
import com.ss.android.ugc.aweme.service.PrivacyServiceImpl;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1164, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1164 implements IPrivacyService {
    public static final AnonymousClass1164 LIZIZ = new AnonymousClass1164();
    public final /* synthetic */ IPrivacyService LIZ = PrivacyServiceImpl.LJJII();

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LIZ(String str) {
        this.LIZ.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LIZIZ(Triple<Integer, Integer, Boolean> originPermissionData, Triple<Integer, Integer, Boolean> latestPermissionData, boolean z, Pair<Boolean, Boolean> checkData, String str, String creationId, String checkStack, String scene) {
        Intrinsics.checkNotNullParameter(originPermissionData, "originPermissionData");
        Intrinsics.checkNotNullParameter(latestPermissionData, "latestPermissionData");
        Intrinsics.checkNotNullParameter(checkData, "checkData");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(checkStack, "checkStack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZIZ(originPermissionData, latestPermissionData, z, checkData, str, creationId, checkStack, scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC748960TJj LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LIZLLL(String str, String str2, List list) {
        this.LIZ.LIZLLL(str, str2, list);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJ(Aweme aweme, String str) {
        return this.LIZ.LJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final Observable<Boolean> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJI(Aweme aweme) {
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJII(String str, List list) {
        this.LIZ.LJII(str, list);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC1024670cf8 LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC1232160i3n LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIIJ(Aweme aweme, String str) {
        return this.LIZ.LJIIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC821760W5j LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJIIL(C1FTD trackInfo, Integer num, Integer num2, Integer num3, String str) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        this.LIZ.LJIIL(trackInfo, num, num2, num3, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final AnonymousClass1149 LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIJ(Aweme aweme, String str) {
        return this.LIZ.LJIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final InterfaceC19301810Wn LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final String LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJIL(int i, int i2, String str) {
        this.LIZ.LJIL(i, i2, str);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final boolean LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final void LJJI(InterfaceC1921550zzi interfaceC1921550zzi, String str, Function2 function2) {
        this.LIZ.LJJI(interfaceC1921550zzi, str, function2);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final AnonymousClass1167 LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final Map<String, String> getDefaultMapForMoment() {
        return this.LIZ.getDefaultMapForMoment();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyService
    public final String replaceBrand(String str, Map<String, String> map) {
        return this.LIZ.replaceBrand(str, map);
    }
}
