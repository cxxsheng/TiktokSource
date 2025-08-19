package X;

import Y.ACListenerS554S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerPreviewStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431600nFT extends AbstractC1432810nHQ {
    public final Context c;
    public final LiveEffectContextFactoryDelegate$Type d;
    public final LiveEffectScene e;
    public final String f;
    public final MutableLiveData<C1361270lQ2> g;
    public final Map<String, String> h;
    public C1431610nFU i;

    public final void bl1() {
        ((LinkedHashMap) this.h).clear();
        if (this.e == LiveEffectScene.GiftMenuPreview) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.d).LIZ().removeCurrentPanelSticker(this.f, "stopPreview");
        } else {
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.d).LIZ().setStickerPaths(new String[0], new int[0], "");
            C1435400nLb.LIZ(this.d).LIZ().LJJLIIIJ();
        }
    }

    public final void Zk1() {
        Sticker sticker;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AZk1;
        C1361270lQ2 value = this.g.getValue();
        if (value != null && (sticker = value.LIZIZ) != null) {
            StickerDialogUIViewModel stickerDialogUIViewModel = (StickerDialogUIViewModel) C1431410nFA.LIZ(this.e, StickerDialogUIViewModel.class);
            if (stickerDialogUIViewModel != null) {
                Map<String, String> extra = this.h;
                Intrinsics.checkNotNullParameter(extra, "extra");
                ((LinkedHashMap) stickerDialogUIViewModel.o).clear();
                stickerDialogUIViewModel.o.putAll(extra);
            }
            LiveEffectScene liveEffectScene = this.e;
            if (liveEffectScene != LiveEffectScene.GiftMenuPreview && liveEffectScene != LiveEffectScene.GiftMenuLive) {
                C1431610nFU c1431610nFU = this.i;
                C1431610nFU c1431610nFU2 = new C1431610nFU();
                if (c1431610nFU != null) {
                    c1431610nFU2.LIZ = c1431610nFU.LIZ;
                    c1431610nFU2.LIZIZ = c1431610nFU.LIZIZ;
                    c1431610nFU2.LIZJ = c1431610nFU.LIZJ;
                    c1431610nFU2.LIZLLL = c1431610nFU.LIZLLL;
                    c1431610nFU2.LJ = c1431610nFU.LJ;
                    c1431610nFU2.LJFF = c1431610nFU.LJFF;
                    c1431610nFU2.LJI = c1431610nFU.LJI;
                    c1431610nFU2.LJII = c1431610nFU.LJII;
                    c1431610nFU2.LJIIIIZZ = c1431610nFU.LJIIIIZZ;
                    c1431610nFU2.LJIIIZ = c1431610nFU.LJIIIZ;
                    c1431610nFU2.LJIIJ = c1431610nFU.LJIIJ;
                }
                HashMap map = new HashMap(this.h);
                dl1(StickerPreviewStatus.None, null, MapsKt__MapsKt.emptyMap(), null);
                StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(this.e, StickerRenderViewModel.class);
                if (stickerRenderViewModel != null) {
                    stickerRenderViewModel.Zk1(sticker, true, c1431610nFU2, map);
                }
            } else {
                StickerDialogUIViewModel stickerDialogUIViewModel2 = (StickerDialogUIViewModel) C1431410nFA.LIZ(liveEffectScene, StickerDialogUIViewModel.class);
                if (stickerDialogUIViewModel2 != null && (interfaceC1616790s4AZk1 = stickerDialogUIViewModel2.Zk1()) != null) {
                    interfaceC1616790s4AZk1.LIZ(Unit.INSTANCE);
                }
            }
            ((LinkedHashMap) this.h).clear();
        }
    }

    public final void cl1() {
        Context context;
        List<String> list = LiveEffectContext.LJII;
        Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(this.d).LIZ().getCurrentSticker(C1431860nFt.LIZLLL));
        if (C1424270n3e.LIZ.getValue().booleanValue() && this.e == LiveEffectScene.Live && sticker != null && (context = this.c) != null) {
            ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30(this, sticker, 76);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), IRoom.class);
            C0BVD.LIZ().getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJJI = false;
            c297850BfA.LIZLLL = "当前已佩戴其他特效，是否替换为当前特效？";
            builder.LIZJ(1, "稍后再说", new DialogInterface.OnClickListener() { // from class: X.0nFV
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LIZJ(0, "确认", new ACListenerS554S0100000_30(aLambdaS555S0200000_30, 53));
            builder.LIZLLL(1, false);
            builder.LIZLLL(0, true);
            builder.LJII();
            return;
        }
        Zk1();
    }

    public final void al1(Sticker sticker, Map<String, String> map) {
        ((LinkedHashMap) this.h).clear();
        this.h.putAll(map);
        if (this.e == LiveEffectScene.GiftMenuPreview) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.d).LIZ().removeCurrentPanelSticker(this.f, "startPreview");
            C1435400nLb.LIZ(this.d).LIZ().addCurrentSticker(this.f, sticker, "startPreview");
            return;
        }
        C1433790nJ0 c1433790nJ0 = new C1433790nJ0(this.d);
        if (c1433790nJ0.LJIIJJI == null) {
            c1433790nJ0.LJIIJJI = new C1433680nIp();
        }
        C1431630nFW c1431630nFWLIZ = c1433790nJ0.LJIIJJI.LIZ(sticker);
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.d).LIZ().setStickerPaths((String[]) c1431630nFWLIZ.LIZ.toArray(new String[0]), CollectionsKt___CollectionsKt.toIntArray(c1431630nFWLIZ.LIZIZ), c1431630nFWLIZ.LIZJ);
        C1435400nLb.LIZ(this.d).LIZ().LJJL();
    }

    public C1431600nFT(Context context, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.c = context;
        this.d = type;
        this.e = scene;
        this.f = panel;
        this.g = new MutableLiveData<>(new C1361270lQ2(StickerPreviewStatus.None, null));
        this.h = new LinkedHashMap();
    }

    public final void dl1(StickerPreviewStatus status, Sticker sticker, Map<String, String> extraInfo, C1431610nFU c1431610nFU) {
        Sticker sticker2;
        StickerPreviewStatus stickerPreviewStatus;
        StickerPreviewStatus stickerPreviewStatus2;
        Sticker sticker3;
        Sticker sticker4;
        StickerPreviewStatus stickerPreviewStatus3;
        Sticker sticker5;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.i = c1431610nFU;
        C1361270lQ2 value = this.g.getValue();
        C1361270lQ2 c1361270lQ2 = new C1361270lQ2(status, sticker);
        this.g.setValue(c1361270lQ2);
        if (this.e == LiveEffectScene.GiftMenuPreview) {
            if (value != null && (stickerPreviewStatus3 = value.LIZ) != StickerPreviewStatus.None) {
                StickerPreviewStatus stickerPreviewStatus4 = StickerPreviewStatus.Downgrade;
                if (stickerPreviewStatus3 == stickerPreviewStatus4) {
                    if (c1361270lQ2.LIZ == stickerPreviewStatus4 && (sticker5 = c1361270lQ2.LIZIZ) != null) {
                        al1(sticker5, extraInfo);
                        return;
                    } else {
                        bl1();
                        return;
                    }
                }
                return;
            }
            if (c1361270lQ2.LIZ != StickerPreviewStatus.Downgrade || (sticker4 = c1361270lQ2.LIZIZ) == null) {
                return;
            }
            al1(sticker4, extraInfo);
            return;
        }
        if (value != null && (stickerPreviewStatus = value.LIZ) == (stickerPreviewStatus2 = StickerPreviewStatus.Preview)) {
            if (stickerPreviewStatus != stickerPreviewStatus2) {
                return;
            }
            if (c1361270lQ2.LIZ == stickerPreviewStatus2 && (sticker3 = c1361270lQ2.LIZIZ) != null) {
                al1(sticker3, extraInfo);
                return;
            } else {
                bl1();
                return;
            }
        }
        if (c1361270lQ2.LIZ != StickerPreviewStatus.Preview || (sticker2 = c1361270lQ2.LIZIZ) == null) {
            return;
        }
        al1(sticker2, extraInfo);
    }
}
