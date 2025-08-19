package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.LiveDuetParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701230RVu extends C0RQ2 implements ByteXGenericLifecycleObserver {
    public final ShortVideoContext b;
    public final Function2<String, String, Unit> c;
    public final Function1<List<String>, Unit> d;
    public UploadPicData e;
    public Effect f;
    public String g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C0RQ2
    public final void LJ() {
        LJIIIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJIIIZ();
        C701270RVy.LIZIZ = true;
    }

    public final void LJIIIZ() {
        String algorithmImgK;
        UploadPicData uploadPicData = this.e;
        if (uploadPicData != null && (algorithmImgK = uploadPicData.getAlgorithmImgK()) != null) {
            this.c.invoke(algorithmImgK, "");
        }
        this.e = null;
        this.f = null;
        this.g = null;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return this.b.LJJIJ();
    }

    public final void LJIIIIZZ(String str) {
        Function1<List<String>, Unit> function1;
        UploadPicData uploadPicData;
        if (FileUtils.LIZJ(str) && (uploadPicData = this.e) != null) {
            Function2<String, String, Unit> function2 = this.c;
            String algorithmImgK = uploadPicData.getAlgorithmImgK();
            String str2 = "";
            if (algorithmImgK == null) {
                algorithmImgK = "";
            }
            if (str != null) {
                str2 = str;
            }
            function2.invoke(algorithmImgK, str2);
            this.g = str;
        }
        if (str != null && (function1 = this.d) != null) {
            function1.invoke(CollectionsKt__CollectionsJVMKt.listOf(str));
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        File file;
        Effect effect;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect2 = session.LIZ;
        if (effect2 == null || (effect = this.f) == null || !Intrinsics.areEqual(effect.getEffectId(), effect2.getEffectId())) {
            LJIIIZ();
        }
        if (this.e == null) {
            this.e = new UploadPicData();
        }
        UploadPicData uploadPicData = this.e;
        String path = null;
        if (uploadPicData != null) {
            if (!uploadPicData.isValid()) {
                uploadPicData.parseAlgorithm(effect2.getSdkExtra(), null);
                C701270RVy.LIZJ = uploadPicData.getEffectSdkExtra().getPl().getGuide();
                C701270RVy.LIZIZ = uploadPicData.getEffectSdkExtra().getPl().getLoading();
            }
            uploadPicData.setStickerId(effect2.getEffectId());
            uploadPicData.parseStickerExtra(effect2.getExtra());
            this.f = effect2;
        }
        if (this.g == null) {
            LiveDuetParam liveDuetParam = this.b.o4;
            if (liveDuetParam.b == null) {
                liveDuetParam.b = liveDuetParam.LIZ();
            }
            File[] fileArr = liveDuetParam.b;
            if (fileArr != null && (file = (File) ArraysKt___ArraysKt.firstOrNull(fileArr)) != null) {
                path = file.getPath();
            }
            this.g = path;
        }
        String str = this.g;
        if (str != null) {
            LJIIIIZZ(str);
        }
    }

    public C701230RVu(AppCompatActivity activity, ObjectContainer diContainer, ShortVideoContext shortVideoContext, Function2 doAnimateImageToPreview, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(doAnimateImageToPreview, "doAnimateImageToPreview");
        this.b = shortVideoContext;
        this.c = doAnimateImageToPreview;
        this.d = function1;
        C0R66.LJ(diContainer, activity, false).getLifecycle().addObserver(this);
    }
}
