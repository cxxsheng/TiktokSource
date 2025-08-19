package X;

import O.O;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314401Fbn {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public long LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public C2314401Fbn() {
        this.LIZ = "";
        this.LIZIZ = -1;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = -1;
        this.LJII = 0L;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0L;
        this.LJIIJ = -1;
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILL = "";
    }

    public final String toString() {
        return O.C("primaryKey: ", this.LIZ, ", type: ", Integer.valueOf(this.LIZIZ), ", effectId: ", this.LIZJ, ", panel: ", this.LIZLLL, ", resource_id: ", this.LJ, ", uri: ", this.LJFF, ", biz_space: ", Integer.valueOf(this.LJI), ", last_access_time: ", Long.valueOf(this.LJII), ", use_count: ", Integer.valueOf(this.LJIIIIZZ), ", file_size: ", Long.valueOf(this.LJIIIZ), ", source: ", Integer.valueOf(this.LJIIJ), ", model_name: ", this.LJIIJJI, ", resource_name: ", this.LJIIL, ", md5: ", this.LJIILIIL, ", resource_type: ", this.LJIILJJIL, ", version: ", this.LJIILL);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2314401Fbn(RemoteAssetModel remoteAssetModel) {
        long file_size;
        this();
        Intrinsics.checkNotNullParameter(remoteAssetModel, "remoteAssetModel");
        this.LIZ = remoteAssetModel.getId();
        this.LJ = remoteAssetModel.getId();
        this.LJIILIIL = remoteAssetModel.getFile_uri();
        this.LJIILJJIL = remoteAssetModel.getResource_type();
        this.LJIIL = remoteAssetModel.getName();
        this.LIZIZ = 6;
        this.LJIILL = remoteAssetModel.getVersion();
        this.LJII = System.currentTimeMillis();
        String filePath = remoteAssetModel.getFilePath();
        this.LJFF = filePath == null ? "" : filePath;
        this.LJIIJ = 0;
        if (remoteAssetModel.getLocalFileSize() != -1) {
            file_size = remoteAssetModel.getLocalFileSize();
        } else {
            file_size = remoteAssetModel.getFile_size();
        }
        this.LJIIIZ = file_size;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2314401Fbn(Effect effect) {
        this();
        Intrinsics.checkNotNullParameter(effect, "effect");
        String strExpectedMd5 = EffectKt.expectedMd5(effect);
        this.LIZ = strExpectedMd5 == null ? "" : strExpectedMd5;
        this.LIZIZ = 0;
        this.LIZJ = effect.getEffect_id();
        this.LIZLLL = effect.getPanel();
        this.LJ = effect.getResource_id();
        this.LJFF = effect.getUnzipPath();
        this.LJII = System.currentTimeMillis();
        this.LJIIJ = 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2314401Fbn(ModelInfo modelInfo, String modelFilePath) {
        this();
        Intrinsics.checkNotNullParameter(modelInfo, "modelInfo");
        Intrinsics.checkNotNullParameter(modelFilePath, "modelFilePath");
        this.LIZ = C2314831FcU.LIZ(modelInfo);
        this.LIZIZ = 1;
        this.LJFF = modelFilePath;
        this.LJII = System.currentTimeMillis();
        this.LJIIJ = 0;
        this.LJIIJJI = modelInfo.getName();
    }
}
