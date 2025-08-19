package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Alr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193241Alr extends AbstractC1363300lTJ {
    public static BulletCardView g;
    public final ViewStub e;
    public final View f;

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJLI() {
        this.f.setVisibility(8);
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJ() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, g);
        }
        this.f.setVisibility(0);
    }

    @Override // X.AbstractC1363300lTJ
    public final ViewGroup LJIJI() {
        View viewInflate = this.e.inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        LJJ();
        return viewGroup;
    }

    public final void LJIL() {
        ViewGroup viewGroup;
        BulletCardView bulletCardViewLJJ = LJJ();
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 != null && viewGroup2.indexOfChild(bulletCardViewLJJ) == -1) {
            if (bulletCardViewLJJ.getParent() != null) {
                ViewParent parent = bulletCardViewLJJ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bulletCardViewLJJ);
                }
            }
            ViewGroup viewGroup3 = this.d;
            if (viewGroup3 != null) {
                viewGroup3.addView(bulletCardViewLJJ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public final BulletCardView LJJ() {
        DspPlaylist dspPlaylistLJIILIIL;
        ?? EmptyList;
        String strLIZIZ;
        MiniLunaPlayParams miniLunaPlayParams;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        LunaDailyMixPlaylist lunaDailyMixPlaylist;
        List<MDLunaDataSource> listLJIJI;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        BulletCardView bulletCardView = g;
        if (bulletCardView == null) {
            synchronized (this) {
                bulletCardView = g;
                if (bulletCardView == null) {
                    Context context = this.e.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    bulletCardView = new BulletCardView(context, null, 0);
                    bulletCardView.setId(R.id._45__res_0x7f0ac9bf);
                    SceneContextHookUtil.setViewInvokePoint(bulletCardView, "com.ss.android.ugc.aweme.minilunaplayer.MDLunaForwardingViewController.getCardIfNullAndStoreIt()");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletCardView, new ViewGroup.LayoutParams(-1, -1));
                    InterfaceC2193541AmL interfaceC2193541AmL = this.a;
                    PageContext pageContextLJIILIIL = null;
                    if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
                        dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL2.LJIILIIL();
                    } else {
                        dspPlaylistLJIILIIL = null;
                    }
                    if ((dspPlaylistLJIILIIL instanceof LunaDailyMixPlaylist) && (lunaDailyMixPlaylist = (LunaDailyMixPlaylist) dspPlaylistLJIILIIL) != null && (listLJIJI = lunaDailyMixPlaylist.LJIJI()) != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJI, 10));
                        for (MDLunaDataSource mDLunaDataSource : listLJIJI) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("groupId", mDLunaDataSource.getId());
                            linkedHashMap.put("previewUrl", mDLunaDataSource.getCoverUrl());
                            String str = mDLunaDataSource.LJIIJJI;
                            if (str == null) {
                                str = "";
                            }
                            linkedHashMap.put("name", str);
                            String str2 = mDLunaDataSource.LJIIL;
                            if (str2 == null) {
                                str2 = "";
                            }
                            linkedHashMap.put("author", str2);
                            EmptyList.add(linkedHashMap);
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C21288818Ct.LIZ.getClass();
                    C21289318Cy c21289318CyLIZIZ = C21288818Ct.LIZIZ().LIZIZ();
                    if (c21289318CyLIZIZ != null && (strLIZIZ = c21289318CyLIZIZ.LIZIZ()) != null) {
                        BulletContextManager companion = BulletContextManager.Companion.getInstance();
                        Uri uri = Uri.parse(strLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        BulletContext orCreateContext = companion.getOrCreateContext("default_bid", uri, null, false, null);
                        BulletContainerContext containerContext = orCreateContext.getContainerContext();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("trackItems", EmptyList);
                        HashMap map = new HashMap();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
                        if (interfaceC2193541AmL2 != null) {
                            pageContextLJIILIIL = interfaceC2193541AmL2.LJIILIIL();
                        }
                        MiniLunaLoggerUtil.LIZ(eventMapBuilderNewBuilder, C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI));
                        InterfaceC2193541AmL interfaceC2193541AmL3 = this.a;
                        if (interfaceC2193541AmL3 == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL3.LJLLLL()) == null || (miniLunaPlayParams = abstractC2194381AnhLJLLLL.LJIIJJI()) == null) {
                            miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
                        }
                        MiniLunaLoggerUtil.LJFF(eventMapBuilderNewBuilder, miniLunaPlayParams);
                        map.putAll(eventMapBuilderNewBuilder.builder());
                        linkedHashMap2.put("eventParams", map);
                        linkedHashMap2.put("disableMiniDiversion", Long.valueOf(DisableMiniDiversion.LIZ()));
                        containerContext.setGlobalProps(linkedHashMap2);
                        Uri uri2 = Uri.parse(strLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        bulletCardView.loadUri(uri2, null, orCreateContext, null, null);
                    }
                    g = bulletCardView;
                }
            }
        }
        return bulletCardView;
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJ(C2194521Anv c2194521Anv) {
        LJIIZILJ(c2194521Anv);
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIIZILJ(C2194521Anv c2194521Anv) {
        String miniPage;
        PageContext pageContextLJIILIIL;
        MiniLunaPageParams miniLunaPageParams;
        LJIL();
        DiversionFromAction diversionFromAction = DiversionFromAction.TO_LUNA_PLAY_MORE;
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL()) != null && (miniLunaPageParams = pageContextLJIILIIL.f) != null) {
            miniPage = miniLunaPageParams.getMiniPage();
        } else {
            miniPage = null;
        }
        C2189261AfR.LIZIZ.LIZIZ(new C19902512nE(diversionFromAction, miniPage));
    }

    public C2193241Alr(ViewStub mVsLunaForwarding, View bottomParentView) {
        Intrinsics.checkNotNullParameter(mVsLunaForwarding, "mVsLunaForwarding");
        Intrinsics.checkNotNullParameter(bottomParentView, "bottomParentView");
        this.e = mVsLunaForwarding;
        this.f = bottomParentView;
    }
}
