package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1665610tKu implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ InterfaceC1665500tKj a;
    public final /* synthetic */ InteractStickerLayoutManager b;
    public final /* synthetic */ Integer c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        List list;
        C1665370tKW c1665370tKWLIZ;
        int measuredWidth;
        int measuredHeight;
        String str;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        View view;
        View view2;
        View view3;
        View view4;
        int i;
        InterfaceC1654620t3B interfaceC1654620t3B;
        if (((View) this.a).getWidth() != 0 && ((View) this.a).getHeight() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) this.a).getViewTreeObserver(), this);
            InteractStickerStruct struct = this.a.getStruct();
            if (struct != null) {
                InteractStickerLayoutManager interactStickerLayoutManager = this.b;
                InterfaceC1665500tKj interfaceC1665500tKj = this.a;
                Integer num = this.c;
                NormalTrackTimeStamp trackTimeStampCache = struct.getTrackTimeStampCache();
                int i2 = 0;
                Float fValueOf4 = null;
                if (trackTimeStampCache == null) {
                    try {
                        list = (List) C09E0.LIZ().fromJson(struct.getTrackList(), new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0kJH
                        }.getType());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.oth5.sti25", "gint4stiloc1", "java/lang/Exception", ProfileManager.VERSION);
                        ToolsLogUtil.e(C418520GMl.LIZIZ, "[InteractStickerLayoutManager:getInteractStickerLocation]" + e.getMessage());
                        list = null;
                    }
                    if (!C410370FwG.LIZ(list)) {
                        Intrinsics.checkNotNull(list);
                        trackTimeStampCache = (NormalTrackTimeStamp) list.get(0);
                        struct.setTrackTimeStampCache(trackTimeStampCache);
                    } else {
                        return;
                    }
                }
                if (trackTimeStampCache != null) {
                    InteractStickerParams interactStickerParams = interactStickerLayoutManager.LIZIZ;
                    if (interactStickerParams != null && (interfaceC1654620t3B = interactStickerParams.LJIILIIL) != null) {
                        c1665370tKWLIZ = interfaceC1654620t3B.LIZ();
                    } else {
                        c1665370tKWLIZ = null;
                    }
                    C1665620tKv c1665620tKv = interactStickerLayoutManager.LIZJ;
                    int i3 = c1665620tKv.LIZJ;
                    if (!C21629519e6.LJJJIL(interactStickerLayoutManager.LJIIIIZZ)) {
                        if (c1665370tKWLIZ != null) {
                            i = c1665370tKWLIZ.LIZJ;
                        } else {
                            i = 0;
                        }
                        i3 += i;
                    }
                    int i4 = interactStickerLayoutManager.LIZJ.LIZLLL;
                    if (!C21629519e6.LJJJIL(interactStickerLayoutManager.LJIIIIZZ)) {
                        if (c1665370tKWLIZ != null) {
                            i2 = c1665370tKWLIZ.LIZLLL;
                        }
                        i4 += i2;
                    }
                    int i5 = c1665620tKv.LIZ;
                    int i6 = c1665620tKv.LIZIZ;
                    c1665620tKv.getClass();
                    C1665620tKv c1665620tKv2 = new C1665620tKv(i5, i6, i3, i4);
                    InteractStickerContainer interactStickerContainer = interactStickerLayoutManager.LIZ;
                    if (StickersContainerUnify.useNewStickerPosition(struct) || C21629519e6.LJJJIL(interactStickerLayoutManager.LJIIIIZZ)) {
                        measuredWidth = interactStickerLayoutManager.LIZ.getMeasuredWidth();
                    } else if (interactStickerLayoutManager.LIZIZ != null && c1665370tKWLIZ != null) {
                        measuredWidth = c1665370tKWLIZ.LIZ;
                    } else {
                        measuredWidth = interactStickerLayoutManager.LIZJ.LIZ;
                    }
                    if (StickersContainerUnify.useNewStickerPosition(struct)) {
                        measuredHeight = interactStickerLayoutManager.LIZ.getHeight();
                    } else if (C21629519e6.LJJJIL(interactStickerLayoutManager.LJIIIIZZ)) {
                        measuredHeight = interactStickerLayoutManager.LIZ.getMeasuredHeight();
                    } else if (interactStickerLayoutManager.LIZIZ != null && c1665370tKWLIZ != null) {
                        measuredHeight = c1665370tKWLIZ.LIZIZ;
                    } else {
                        measuredHeight = interactStickerLayoutManager.LIZJ.LIZIZ;
                    }
                    interfaceC1665500tKj.Y9(struct, trackTimeStampCache, c1665620tKv2, interactStickerContainer, measuredWidth, measuredHeight, num);
                    C418520GMl c418520GMl = C418520GMl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[InteractStickerLayoutManager#adjustPosition] sticker position, text=");
                    FlashMobInfoStruct flashMobInfoStruct = struct.flashMobInfo;
                    if (flashMobInfoStruct != null) {
                        str = flashMobInfoStruct.text;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(", stickerView.x：");
                    boolean z = interfaceC1665500tKj instanceof View;
                    if (z && (view4 = (View) interfaceC1665500tKj) != null) {
                        fValueOf = Float.valueOf(view4.getX());
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    sb.append(", stickerView.y：");
                    if (z && (view3 = (View) interfaceC1665500tKj) != null) {
                        fValueOf2 = Float.valueOf(view3.getY());
                    } else {
                        fValueOf2 = null;
                    }
                    sb.append(fValueOf2);
                    sb.append(", stickerView.scale：");
                    if (z && (view2 = (View) interfaceC1665500tKj) != null) {
                        fValueOf3 = Float.valueOf(view2.getScaleX());
                    } else {
                        fValueOf3 = null;
                    }
                    sb.append(fValueOf3);
                    sb.append(", stickerView.scale：");
                    if (z && (view = (View) interfaceC1665500tKj) != null) {
                        fValueOf4 = Float.valueOf(view.getScaleX());
                    }
                    sb.append(fValueOf4);
                    ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                }
            }
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1665610tKu(InterfaceC1665500tKj interfaceC1665500tKj, InteractStickerLayoutManager interactStickerLayoutManager, Integer num) {
        this.a = interfaceC1665500tKj;
        this.b = interactStickerLayoutManager;
        this.c = num;
    }
}
