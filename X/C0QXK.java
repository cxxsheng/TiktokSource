package X;

import android.content.Context;
import android.util.SparseArray;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QXK {
    public final Context LIZ;
    public final Scene LIZIZ;
    public final AvAlbumModel LIZJ;
    public final ArrayList<EditMediaModel> LIZLLL;
    public final List<MyMediaModel> LJ;
    public final C0QXN LJFF;
    public long LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final SparseArray<MyMediaModel> LJIIIZ;
    public final RenamedLruCache<String, String> LJIIJ;

    public final HashMap<String, Integer> LIZIZ() {
        return (HashMap) this.LJIIIIZZ.getValue();
    }

    public final void LIZ(EditMediaModel editMediaModel, String str) {
        int iIntValue;
        LivePhotoMode livePhotoModeLIZLLL;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryAndAddImages preSelectMediaPaths file exist not in album path ");
        sb.append(str);
        ToolsLogUtil.e(c418110GKw, new IllegalStateException(StringBuilderCache.release(sb)));
        Integer num = LIZIZ().get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        MyMediaModel myMediaModel = new MyMediaModel(str.hashCode());
        myMediaModel.setFileLocalUriPath(str);
        myMediaModel.setType(editMediaModel.getType());
        myMediaModel.setSubtype(editMediaModel.getSubtype());
        myMediaModel.x = editMediaModel.getLivePhotoExportModel();
        Integer livePhotoState = editMediaModel.getLivePhotoState();
        if (livePhotoState == null || (livePhotoModeLIZLLL = C0TWZ.LIZLLL(livePhotoState.intValue())) == null) {
            livePhotoModeLIZLLL = LivePhotoMode.UNKNOWN;
        }
        myMediaModel.LIZLLL(livePhotoModeLIZLLL);
        myMediaModel.b = iIntValue + 1;
        this.LJIIIZ.put(iIntValue, myMediaModel);
    }

    public C0QXK(Context context, Scene scene, AvAlbumModel avAlbumModel, ArrayList selectedModels, List mAllDataList, C0QXM onPreSelectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(selectedModels, "selectedModels");
        Intrinsics.checkNotNullParameter(mAllDataList, "mAllDataList");
        Intrinsics.checkNotNullParameter(onPreSelectListener, "onPreSelectListener");
        this.LIZ = context;
        this.LIZIZ = scene;
        this.LIZJ = avAlbumModel;
        this.LIZLLL = selectedModels;
        this.LJ = mAllDataList;
        this.LJFF = onPreSelectListener;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 242));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 241));
        this.LJIIIZ = new SparseArray<>();
        this.LJIIJ = new RenamedLruCache<>(50);
    }
}
