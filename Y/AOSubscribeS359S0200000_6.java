package Y;

import X.C284780AzB;
import android.content.SharedPreferences;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ktv.common.model.api.GetKtvSingingHotResultResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.window.shop.widget.ToolBarView;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AOSubscribeS359S0200000_6 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<JSONObject> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS359S0200000_6 aOSubscribeS359S0200000_6, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(FastJSONObject.anyToJSONObject(GsonHelper.get(), (GetKtvSingingHotResultResponse) aOSubscribeS359S0200000_6.l0).put("start_time", ((KtvRoomAnchorController) aOSubscribeS359S0200000_6.l1).LJIIL / 1000));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$2(AOSubscribeS359S0200000_6 aOSubscribeS359S0200000_6, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((Uri) ((Ref.ObjectRef) aOSubscribeS359S0200000_6.l0).element);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(((RemoteImageView) aOSubscribeS359S0200000_6.l1).getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0BuU
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("displayQRCode, failed, ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                C20670515no.LIZIZ(StringBuilderCache.release(sb));
                it.onNext(Boolean.FALSE);
                it.onComplete();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                C20670515no.LIZIZ("displayQRCode, Fresco set");
                it.onNext(Boolean.TRUE);
                it.onComplete();
            }
        });
        ((RemoteImageView) aOSubscribeS359S0200000_6.l1).setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static final void subscribe$1(AOSubscribeS359S0200000_6 aOSubscribeS359S0200000_6, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ToolBarView toolBarView = (ToolBarView) aOSubscribeS359S0200000_6.l0;
        C284780AzB c284780AzB = (C284780AzB) aOSubscribeS359S0200000_6.l1;
        toolBarView.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter_type_");
        sb.append(c284780AzB.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(((ToolBarView) aOSubscribeS359S0200000_6.l0).getContext(), "ec_window", 0);
        boolean z = sharedPreferences.getBoolean(strRelease, false);
        if (!z) {
            sharedPreferences.edit().putBoolean(strRelease, true).apply();
            it.onNext(Boolean.valueOf(z));
        } else {
            it.onNext(Boolean.valueOf(z));
        }
    }

    public AOSubscribeS359S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
