package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390150mAc {
    public static boolean LIZJ(InterfaceC1390160mAd interfaceC1390160mAd) {
        if (!FileUtils.LIZJ(interfaceC1390160mAd.LJ()) || !Keva.getRepo("duet_layout").getBoolean(interfaceC1390160mAd.LIZLLL(), false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(InterfaceC1390160mAd interfaceC1390160mAd) throws Throwable {
        Keva repo = Keva.getRepo("duet_layout");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        int i = repo.getInt(interfaceC1390160mAd.LJI(), 0);
        interfaceC1390160mAd.LJFF();
        if (i < 1) {
            repo.storeBoolean(interfaceC1390160mAd.LIZLLL(), false);
            String strLJI = interfaceC1390160mAd.LJI();
            interfaceC1390160mAd.LJFF();
            repo.storeInt(strLJI, 1);
        }
        if (repo.getBoolean(interfaceC1390160mAd.LIZLLL(), false)) {
            return true;
        }
        File file = new File(interfaceC1390160mAd.LJ());
        if (!file.exists() && !file.mkdirs()) {
            return false;
        }
        try {
            InputStream inputStreamOpen = C2268221DjV.LIZIZ().getAssets().open(interfaceC1390160mAd.LIZ());
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C0HQ2.LJ(inputStreamOpen, absolutePath);
            repo.storeBoolean(interfaceC1390160mAd.LIZLLL(), true);
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.due.due14", "copasstfi", "java/io/IOException", ProfileManager.VERSION);
            StorageManagerService.LIZ().showStorageFullDialog();
            return false;
        }
    }

    public static Effect LIZIZ(InterfaceC1390160mAd interfaceC1390160mAd) {
        Effect effectLIZJ = interfaceC1390160mAd.LIZJ();
        if (effectLIZJ == null) {
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect.setName(interfaceC1390160mAd.getEffectName());
            effect.setUnzipPath(interfaceC1390160mAd.LJ());
            effect.setExtra(interfaceC1390160mAd.LIZIZ());
            effect.setSdkExtra("");
            return effect;
        }
        return effectLIZJ;
    }
}
