package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.effectmanager.effect.model.ComposerNode;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xX1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826880xX1 extends RecyclerView.Adapter<C1826900xX3> {
    public ComposerNode a;
    public List<? extends ComposerNode> b;
    public final /* synthetic */ C1826890xX2 c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List listLLLLIL;
        ComposerNode composerNode = this.a;
        if (composerNode != null && (listLLLLIL = LLLLIL(composerNode)) != null) {
            return listLLLLIL.size();
        }
        return 0;
    }

    public C1826880xX1(C1826890xX2 c1826890xX2) {
        this.c = c1826890xX2;
    }

    public static List LLLLIL(ComposerNode composerNode) {
        List listFilterNotNull;
        if (composerNode.children == null) {
            return CollectionsKt__CollectionsJVMKt.listOf(composerNode);
        }
        ArrayList arrayList = new ArrayList();
        List<ComposerNode> list = composerNode.children;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                it.next();
                arrayList.addAll(LLLLIL(composerNode));
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1827240xXb c1827240xXb = this.c.LJ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair pairLIZ = C1827250xXc.LIZ(c1827240xXb, context, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AFLambdaS394S0000000_36.get$arr$(148), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        return new C1826900xX3(this.c, (View) pairLIZ.getFirst(), (EffectResourceStickerView) pairLIZ.getSecond());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0097  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            X.0xX3 r6 = (X.C1826900xX3) r6
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.ComposerNode> r0 = r5.b
            if (r0 == 0) goto L9d
            java.lang.Object r3 = r0.get(r7)
            com.ss.android.ugc.effectmanager.effect.model.ComposerNode r3 = (com.ss.android.ugc.effectmanager.effect.model.ComposerNode) r3
        L11:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            X.0xX2 r0 = r5.c
            kotlin.jvm.functions.Function1<com.ss.android.ugc.effectmanager.effect.model.ComposerNode, kotlin.Unit> r4 = r0.LJFF
            r6.getClass()
            java.lang.String r0 = "node"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.a
            java.lang.String r0 = r3.UI_name
            r1.setText(r0)
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.a
            r0 = 1
            r1.setShowDownloadIcon(r0)
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r2 = r6.a
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.effect
            com.ss.android.ugc.effectmanager.common.model.UrlModel r0 = r0.getIconUrl()
            java.util.List r1 = r0.getUrlList()
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            X.C1369740ldh.LIZJ(r2, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.effect
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L97
            int r0 = r0.length()
            if (r0 == 0) goto L97
            X.0xX2 r0 = r6.b
            X.0RRo r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository r0 = r0.LJJIJIIJIL()
            X.0RWK r2 = r0.LJIIJ()
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r3.effect
            java.lang.String r0 = "effect"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LIZ(r1)
            if (r0 != 0) goto L97
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r0 = r6.a
            r0.LJJ()
        L74:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r2 = r6.a
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 1101(0x44d, float:1.543E-42)
            r1.<init>(r4, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.a
            X.0xX2 r0 = r6.b
            androidx.lifecycle.LiveData<java.util.List<com.ss.android.ugc.effectmanager.effect.model.ComposerNode>> r0 = r0.LIZLLL
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = (java.util.List) r0
            boolean r0 = r0.contains(r3)
            r1.setCustomSelected(r0)
            return
        L97:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r0 = r6.a
            r0.LJIJJLI()
            goto L74
        L9d:
            r3 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1826880xX1.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
