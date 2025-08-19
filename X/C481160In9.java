package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0In9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C481160In9 extends AbstractC481130In6 {
    public final String LJIILL;
    public List<C481020Imv> LJIILLIIL;
    public ArrayList<C481020Imv> LJIIZILJ;
    public List<C481020Imv> LJIJ;
    public List<C481020Imv> LJIJI;
    public ArrayList<C481020Imv> LJIJJ;
    public ArrayList<C481020Imv> LJIJJLI;

    @Override // X.AbstractC481130In6
    public final void LIZJ() {
        LJIIJ();
    }

    @Override // X.AbstractC481130In6
    public final void LJIJI() {
        LJIIIZ();
        LJIIIIZZ();
        LJIIJ();
    }

    @Override // X.AbstractC481130In6
    public final void LJII() {
        LIZIZ(GeckoXAdapter.INVALID_BUCKET_ID);
        LJIIIZ();
        LJIIIIZZ();
        LJIIJ();
        LJIIJJI();
    }

    @Override // X.AbstractC481130In6
    public final List<C481020Imv> LJIILL() {
        ArrayList<C481020Imv> arrayList = this.LJIJJLI;
        if (arrayList == null) {
            C481020Imv c481020Imv = new C481020Imv();
            c481020Imv.LIZ = this.LJIIJ;
            ArrayList<C481020Imv> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
            this.LJIJJLI = arrayListArrayListOf;
            Intrinsics.checkNotNull(arrayListArrayListOf);
            return arrayListArrayListOf;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    @Override // X.AbstractC481130In6
    public List<C481020Imv> LJIIZILJ() {
        this.LJIJJ = new ArrayList<>();
        for (File file : LJIILJJIL()) {
            C481020Imv c481020Imv = new C481020Imv();
            c481020Imv.LIZ = file;
            ArrayList<C481020Imv> arrayList = this.LJIJJ;
            if (arrayList != null) {
                arrayList.add(c481020Imv);
            }
        }
        ArrayList<C481020Imv> arrayList2 = this.LJIJJ;
        Intrinsics.checkNotNull(arrayList2);
        return arrayList2;
    }

    @Override // X.AbstractC481130In6
    public final List<C481020Imv> LJIJ() {
        List<C481020Imv> list = this.LJIILLIIL;
        if (list == null) {
            C481020Imv c481020Imv = new C481020Imv();
            File file = this.LJII;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPackageDirV2");
                file = null;
            }
            c481020Imv.LIZ = file;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
            this.LJIILLIIL = arrayListArrayListOf;
            Intrinsics.checkNotNull(arrayListArrayListOf);
            return arrayListArrayListOf;
        }
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override // X.AbstractC481130In6
    public final List<C481020Imv> LJIJJ() {
        List<C481020Imv> list = this.LJIJI;
        if (list == null) {
            C481020Imv c481020Imv = new C481020Imv();
            File file = this.LJFF;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExternalCacheDir");
                file = null;
            }
            c481020Imv.LIZ = file;
            c481020Imv.LIZIZ = new String[]{"UnityShaderCache"};
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
            this.LJIJI = arrayListArrayListOf;
            Intrinsics.checkNotNull(arrayListArrayListOf);
            return arrayListArrayListOf;
        }
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override // X.AbstractC481130In6
    public final List<C481020Imv> LJIL() {
        List<C481020Imv> list = this.LJIJ;
        if (list == null) {
            C481020Imv c481020Imv = new C481020Imv();
            File file = this.LJIIIZ;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserdataDir");
                file = null;
            }
            c481020Imv.LIZ = file;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv);
            this.LJIJ = arrayListArrayListOf;
            Intrinsics.checkNotNull(arrayListArrayListOf);
            return arrayListArrayListOf;
        }
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override // X.AbstractC481130In6
    public final List<C481020Imv> LIZ() {
        ArrayList<C481020Imv> arrayList = this.LJIIZILJ;
        if (arrayList == null) {
            C481020Imv c481020Imv = new C481020Imv();
            File file = this.LJFF;
            File file2 = null;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExternalCacheDir");
                file = null;
            }
            c481020Imv.LIZ = new File(file, "UnityShaderCache");
            C481020Imv c481020Imv2 = new C481020Imv();
            File file3 = this.LJ;
            if (file3 != null) {
                file2 = file3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mExternalFilesDir");
            }
            c481020Imv2.LIZ = file2;
            ArrayList<C481020Imv> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(c481020Imv, c481020Imv2);
            this.LJIIZILJ = arrayListArrayListOf;
            Intrinsics.checkNotNull(arrayListArrayListOf);
            return arrayListArrayListOf;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    @Override // X.AbstractC481130In6
    public final long LJIJJLI() {
        long jLJIIL;
        long jLJIILIIL = AbstractC481130In6.LJIILIIL(LIZ());
        long jLJIILIIL2 = AbstractC481130In6.LJIILIIL(LJIJJ());
        long jLJIILIIL3 = AbstractC481130In6.LJIILIIL(LJIIZILJ());
        long jLJIILIIL4 = AbstractC481130In6.LJIILIIL(LJIJ());
        long jLJIILIIL5 = AbstractC481130In6.LJIILIIL(LJIL());
        long jLJIILIIL6 = AbstractC481130In6.LJIILIIL(LJIILL());
        File file = this.LJIIIIZZ;
        if (file != null) {
            jLJIIL = AbstractC481130In6.LJIIL(file);
        } else {
            jLJIIL = 0;
        }
        long j = jLJIILIIL + jLJIILIIL2 + jLJIILIIL3 + jLJIILIIL4 + jLJIILIIL5 + jLJIILIIL6 + jLJIIL;
        BdpLogger.i(this.LJIILL, "totalDiskSize [" + this.LJIIJJI + ", " + this.LJIILIIL + ", " + this.LJIIL + "]: " + (j * 9.536743E-7f) + "M (cache:" + (jLJIILIIL * 9.536743E-7f) + "M temp:" + (jLJIILIIL2 * 9.536743E-7f) + "M lib:" + (jLJIILIIL3 * 9.536743E-7f) + "M package:" + (jLJIILIIL4 * 9.536743E-7f) + "M userdata:" + (jLJIILIIL5 * 9.536743E-7f) + "M hdResSize: " + (jLJIILIIL6 * 9.536743E-7f) + "M sharedSize: " + (jLJIIL * 9.536743E-7f) + "M)");
        return j;
    }

    @Override // X.AbstractC481130In6
    public final void LIZIZ(String latestVersion) {
        Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
        File file = this.LIZJ;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFilesDir");
            file = null;
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "mFilesDir.absolutePath");
        C473770IbE.LIZ(latestVersion, absolutePath);
        File parentFile = LJIILJJIL()[0].getParentFile();
        if (parentFile != null) {
            String absolutePath2 = parentFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "it.absolutePath");
            C473770IbE.LIZ(latestVersion, absolutePath2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C481160In9(GameEngineVersion gameEngineVersion, String appid, String versionType, String version) {
        super(gameEngineVersion, appid, versionType, version);
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LJIILL = "StarkClean-UCCleaner";
    }
}
