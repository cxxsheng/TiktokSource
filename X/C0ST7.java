package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ST7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0ST7 implements InterfaceC726230STy {
    public final /* synthetic */ MultiCustomTrackLayout LIZ;

    @Override // X.InterfaceC726230STy
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC726230STy
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC726230STy
    public final Bitmap LJI() {
        Bitmap thumbnailMaskBitmap = this.LIZ.getThumbnailMaskBitmap();
        Intrinsics.checkNotNullExpressionValue(thumbnailMaskBitmap, "access$getThumbnailMaskBitmap(...)");
        return thumbnailMaskBitmap;
    }

    public C0ST7(MultiCustomTrackLayout multiCustomTrackLayout) {
        this.LIZ = multiCustomTrackLayout;
    }

    @Override // X.InterfaceC726230STy
    public final void LJII(int i) {
        C0ST4 c0st4;
        MultiCustomTrackLayout multiCustomTrackLayout = this.LIZ;
        if (multiCustomTrackLayout.f14170m && (c0st4 = multiCustomTrackLayout.s) != null) {
            c0st4.LIZIZ((NLETrackSlot) ((ArrayList) multiCustomTrackLayout.c).get(i));
        }
    }

    @Override // X.InterfaceC726230STy
    public final void LIZLLL(int i) {
        MultiCustomTrackLayout multiCustomTrackLayout;
        C0ST4 c0st4;
        MultiCustomTrackLayout multiCustomTrackLayout2 = this.LIZ;
        if (multiCustomTrackLayout2.f14170m && multiCustomTrackLayout2.LIZJ(i) && (c0st4 = (multiCustomTrackLayout = this.LIZ).s) != null) {
            c0st4.LIZ((NLETrackSlot) ((ArrayList) multiCustomTrackLayout.c).get(i), i);
        }
    }

    @Override // X.InterfaceC726230STy
    public final void LJ(int i) {
        int i2;
        MultiCustomTrackLayout multiCustomTrackLayout = this.LIZ;
        if (!multiCustomTrackLayout.f14170m || (i2 = multiCustomTrackLayout.i) == i) {
            return;
        }
        if (multiCustomTrackLayout.LIZJ(i2)) {
            MultiCustomTrackLayout multiCustomTrackLayout2 = this.LIZ;
            ImageView transition = ((ItemTrackLayout) ((ArrayList) multiCustomTrackLayout2.a).get(multiCustomTrackLayout2.i)).getTransition();
            if (transition != null) {
                transition.setSelected(false);
            }
        }
        MultiCustomTrackLayout multiCustomTrackLayout3 = this.LIZ;
        multiCustomTrackLayout3.i = i;
        C0STD c0std = multiCustomTrackLayout3.d;
        if (c0std != null) {
            c0std.LJJJJLL((NLETrackSlot) ((ArrayList) multiCustomTrackLayout3.c).get(i - 1), (NLETrackSlot) ((ArrayList) this.LIZ.c).get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    @Override // X.InterfaceC726230STy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(int r12) {
        /*
            r11 = this;
            com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout r1 = r11.LIZ
            boolean r0 = r1.f14170m
            r10 = 0
            if (r0 != 0) goto L8
            return r10
        L8:
            if (r12 == 0) goto Lb9
            java.util.List<com.bytedance.ies.nle.editor_jni.NLETrackSlot> r0 = r1.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb9
            int r7 = r12 + (-1)
            r2 = 1
            if (r7 < 0) goto L41
            com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout r0 = r11.LIZ
            java.util.List<com.bytedance.ies.nle.editor_jni.NLETrackSlot> r0 = r0.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r0.get(r7)
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r1 = (com.bytedance.ies.nle.editor_jni.NLETrackSlot) r1
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r1.LJJJLL()
            if (r0 == 0) goto L41
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r1.LJJJLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r0.LIZIZ()
            java.lang.String r0 = r0.LJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L41
            return r2
        L41:
            int r1 = r12 + (-2)
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r1 < 0) goto Lb6
            com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout r0 = r11.LIZ
            java.util.List<com.bytedance.ies.nle.editor_jni.NLETrackSlot> r0 = r0.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r0.get(r1)
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r1 = (com.bytedance.ies.nle.editor_jni.NLETrackSlot) r1
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r1.LJJJLL()
            if (r0 == 0) goto Lb3
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r1.LJJJLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r0.LIZIZ()
            java.lang.String r0 = r0.LJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb3
            r3 = 1
            com.bytedance.ies.nle.editor_jni.NLESegmentTransition r0 = r1.LJJJLL()
            if (r0 == 0) goto Lb1
            long r1 = r0.LIZLLL()
            int r0 = (int) r1
        L7a:
            int r0 = r0 / r5
        L7b:
            r8 = 200(0xc8, double:9.9E-322)
            if (r3 == 0) goto Lae
            long r3 = (long) r0
            long r3 = r3 + r8
        L81:
            com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout r0 = r11.LIZ
            java.util.List<com.bytedance.ies.nle.editor_jni.NLETrackSlot> r0 = r0.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r12)
            com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode r0 = (com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode) r0
            long r1 = r0.getDuration()
            long r5 = (long) r5
            long r1 = r1 / r5
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 < 0) goto Lb9
            com.ss.ugc.android.editor.track.widget.MultiCustomTrackLayout r0 = r11.LIZ
            java.util.List<com.bytedance.ies.nle.editor_jni.NLETrackSlot> r0 = r0.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r7)
            com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode r0 = (com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode) r0
            long r1 = r0.getDuration()
            long r1 = r1 / r5
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto Lb9
            r10 = 1
            return r10
        Lae:
            r3 = 200(0xc8, double:9.9E-322)
            goto L81
        Lb1:
            r0 = 0
            goto L7a
        Lb3:
            r3 = 0
            r0 = 0
            goto L7b
        Lb6:
            r0 = 0
            r3 = 0
            goto L7b
        Lb9:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ST7.LJFF(int):boolean");
    }

    @Override // X.InterfaceC726230STy
    public final Bitmap LIZ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C0STI c0sti = this.LIZ.f14171t;
        if (c0sti != null) {
            return c0sti.LIZ(i, path);
        }
        return null;
    }

    @Override // X.InterfaceC726230STy
    public final void LJIILLIIL(int i, boolean z) throws Resources.NotFoundException {
        MultiCustomTrackLayout multiCustomTrackLayout = this.LIZ;
        if (!multiCustomTrackLayout.f14170m || !multiCustomTrackLayout.LIZJ(i)) {
            return;
        }
        if (i == this.LIZ.getSelectIndex()) {
            MultiCustomTrackLayout multiCustomTrackLayout2 = this.LIZ;
            if (multiCustomTrackLayout2.k != TrackStyle.CLIP) {
                multiCustomTrackLayout2.setClipType(i);
                return;
            } else {
                multiCustomTrackLayout2.setLineType(i);
                return;
            }
        }
        MultiCustomTrackLayout multiCustomTrackLayout3 = this.LIZ;
        multiCustomTrackLayout3.setNormalType(Integer.valueOf(multiCustomTrackLayout3.getSelectIndex()));
        this.LIZ.setClipType(i);
        MultiCustomTrackLayout multiCustomTrackLayout4 = this.LIZ;
        multiCustomTrackLayout4.j = i;
        C0STD c0std = multiCustomTrackLayout4.d;
        if (c0std != null) {
            c0std.b(multiCustomTrackLayout4.getSelectedSegment(), false);
        }
    }

    @Override // X.InterfaceC726230STy
    public final float LJIIJ(int i, long j, HorizontallyState clipOrientation) {
        List<Long> listEmptyList;
        Long l;
        Intrinsics.checkNotNullParameter(clipOrientation, "clipOrientation");
        long jLJIIJJI = (((NLETimeSpaceNode) ((ArrayList) this.LIZ.c).get(i)).LJIIJJI() / 1000) + j;
        C0STI c0sti = this.LIZ.f14171t;
        if (c0sti == null || (listEmptyList = c0sti.LIZIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        float fLIZ = C0SW1.LIZ(15.0f) / C726000STb.LIZIZ();
        if (clipOrientation == HorizontallyState.LEFT) {
            for (int size = listEmptyList.size() - 1; -1 < size; size--) {
                if (jLJIIJJI - fLIZ <= listEmptyList.get(size).longValue() && jLJIIJJI >= listEmptyList.get(size).longValue()) {
                    l = listEmptyList.get(size);
                }
            }
            return 0.0f;
        }
        int size2 = listEmptyList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (jLJIIJJI + fLIZ >= listEmptyList.get(i2).longValue() && jLJIIJJI <= listEmptyList.get(i2).longValue()) {
                l = listEmptyList.get(i2);
            }
        }
        return 0.0f;
        if (l != null) {
            return (l.longValue() - jLJIIJJI) * C726000STb.LIZIZ();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC726230STy
    public final void LIZJ(float f, int i, int i2, int i3) {
        if (this.LIZ.f14170m && i3 == 0) {
            for (int i4 = 0; i4 < i; i4++) {
                View view = (View) ((ArrayList) this.LIZ.a).get(i4);
                view.setTranslationX(view.getTranslationX() + i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("this is index is ");
                sb.append(i4);
                sb.append(" move is ");
                sb.append(f);
                C721270SAw.LJ("MultiCustomTrackLayout", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC726230STy
    public final void LJIIIZ(int i, int i2, int i3, int i4) {
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) ((NLETrackSlot) ((ArrayList) this.LIZ.c).get(i)).LJJLIIIJILLIZJL());
        float fAbs = Math.abs(i2) / C726000STb.LIZIZ();
        Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
        int iLIZ = (int) (fAbs * C721520SBv.LIZ(nLESegmentVideoDynamicCast));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((i3 / C726000STb.LIZIZ()) * C721520SBv.LIZ(nLESegmentVideoDynamicCast));
        if (iLIZ + iRoundToInt > ((NLETrackSlot) ((ArrayList) this.LIZ.c).get(i)).LJJLIIIJILLIZJL().getResource().getDuration() / 1000) {
            iRoundToInt = (((int) ((NLETrackSlot) ((ArrayList) this.LIZ.c).get(i)).LJJLIIIJILLIZJL().getResource().getDuration()) / 1000) - iLIZ;
        }
        MultiCustomTrackLayout multiCustomTrackLayout = this.LIZ;
        C0STD c0std = multiCustomTrackLayout.d;
        if (c0std != null) {
            c0std.LJJIIJ((NLETrackSlot) ((ArrayList) multiCustomTrackLayout.c).get(i), iLIZ, iRoundToInt, i4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start is ");
        sb.append(iLIZ);
        sb.append(" duration is ");
        sb.append(iRoundToInt);
        C721270SAw.LIZIZ("MultiCustomTrackLayout", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC726230STy
    public final void LJIIJJI(int i, float f, int i2, int i3, int i4) {
        C0ST4 c0st4;
        MultiCustomTrackLayout multiCustomTrackLayout = this.LIZ;
        if (multiCustomTrackLayout.f14170m && multiCustomTrackLayout.LIZJ(i4) && (!((ArrayList) this.LIZ.c).isEmpty())) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) ((ArrayList) this.LIZ.c).get(i4);
            if (i != 0) {
                if (i == 1 && (c0st4 = this.LIZ.s) != null) {
                    c0st4.LIZJ(nLETrackSlot, i, i2, i3, i4, f);
                }
            } else {
                C0ST4 c0st42 = this.LIZ.s;
                if (c0st42 != null) {
                    c0st42.LIZJ(nLETrackSlot, i, i2, i3, i4, -f);
                }
            }
            List<ItemTrackLayout> list = this.LIZ.a;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((ItemTrackLayout) next).getIndex() != i4) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ItemTrackLayout itemTrackLayout = (ItemTrackLayout) it2.next();
                if (i == 0) {
                    if (itemTrackLayout.getIndex() < i4) {
                        itemTrackLayout.LJIILL();
                    }
                } else if (i == 1 && itemTrackLayout.getIndex() > i4) {
                    itemTrackLayout.LJIILL();
                }
            }
        }
    }
}
