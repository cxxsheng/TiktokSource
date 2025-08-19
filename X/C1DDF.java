package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDF, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DDF extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final AIEmojiRouteParam c;
    public RecyclerView d;
    public C1403705Uq e;
    public final List<ArtStyleSingle> f;
    public ArtStyleSingle g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void LLJJIJIIJIL() {
        String artId;
        int i;
        ArtStyleSingle artStyleSingle = this.g;
        if (artStyleSingle != null && (artId = artStyleSingle.getArtId()) != null && IMProxy.get().getEmojiService().hasReachLimit(artId)) {
            Context contextRequireSceneContext = this.b.requireSceneContext();
            AIEmojiRouteParam aIEmojiRouteParam = this.c;
            if (aIEmojiRouteParam != null && Intrinsics.areEqual(aIEmojiRouteParam.isFestival(), Boolean.TRUE)) {
                i = R.string.__res_0x7f110464;
            } else {
                i = R.string.__res_0x7f110463;
            }
            CreativeStyleToastFactory.LIZJ(contextRequireSceneContext, getString(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8 A[LOOP:0: B:26:0x00b2->B:28:0x00b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0226 A[SYNTHETIC] */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DDF.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0213, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C1DDF(ObjectContainer diContainer, ShortVideoContext shortVideoContext, AbstractC2274651Dts parentScene, AIEmojiRouteParam aIEmojiRouteParam) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = aIEmojiRouteParam;
        this.f = new ArrayList();
    }
}
