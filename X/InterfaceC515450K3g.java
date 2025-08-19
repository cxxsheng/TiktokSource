package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preload.PreLoadCreateChooseVideoItemViewTask;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0K3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC515450K3g extends C0JX0 {
    Integer LIZ(long j);

    Map<String, Object> LIZIZ(List<? extends MediaModel> list);

    String LIZJ();

    PreLoadCreateChooseVideoItemViewTask LJI(Activity activity, Lifecycle lifecycle);

    void LJIIIZ(AlsComponentBuilder alsComponentBuilder, ScanRecordRootScene scanRecordRootScene);

    void LJIIJ(Context context, MediaModel mediaModel, long j, long j2, Function1<? super C0K3X, Unit> function1);

    MyMediaModel LJIIL(long j);

    String LJIILIIL();

    void getILASDKVersion();
}
