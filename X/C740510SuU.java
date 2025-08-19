package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaComponent;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextTemplateLogicComponent;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740510SuU extends UIScene<C740800Sux, C470660IQz> {
    public static final /* synthetic */ int j = 0;
    public final MutableLiveData<InterfaceC738050SqW> a;
    public final C694510R5y<C740600Sud> b;
    public final C694510R5y<AbstractC727430SYo> c;
    public final C689040Qtf<Boolean> d;
    public InfiniEditTextPanelTopAreaComponent e;
    public InfiniEditTextPanelBottomAreaComponent f;
    public InfiniEditTextTemplateLogicComponent g;
    public final String h;
    public String i;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws IOException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 723), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 724));
        File file = new File(this.h);
        if (!file.exists()) {
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint = new Paint();
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#96000000"));
                canvas.drawRect(0.0f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), paint);
                if (!file.exists() && (file.getParentFile().exists() || file.getParentFile().mkdirs())) {
                    file.createNewFile();
                }
                C442630HHe.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, this.h);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.inf155", "inmas", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0308, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C740510SuU(MutableLiveData currentEditStickerState, C694510R5y editingStickerChangedEvent, C694510R5y panelOperationEvent, C692300Qyv allowAutoUpdateTextAudio) {
        Intrinsics.checkNotNullParameter(currentEditStickerState, "currentEditStickerState");
        Intrinsics.checkNotNullParameter(editingStickerChangedEvent, "editingStickerChangedEvent");
        Intrinsics.checkNotNullParameter(panelOperationEvent, "panelOperationEvent");
        Intrinsics.checkNotNullParameter(allowAutoUpdateTextAudio, "allowAutoUpdateTextAudio");
        this.a = currentEditStickerState;
        this.b = editingStickerChangedEvent;
        this.c = panelOperationEvent;
        this.d = allowAutoUpdateTextAudio;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LJIILJJIL);
        sb.append("/mask.png");
        this.h = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
    /* JADX WARN: Type inference failed for: r8v116, types: [X.0Ski, X.0SuV] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIIJIL(X.InterfaceC738050SqW r70, X.AbstractC734420Skf r71, X.AbstractC740720Sup r72, java.lang.Integer r73, boolean r74) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C740510SuU.LLJJIJIIJIL(X.0SqW, X.0Skf, X.0Sup, java.lang.Integer, boolean):void");
    }
}
