package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateRotateMode;
import com.ss.ugc.android.editor.preview.material.coordinate.CoordinateYTypeEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0200002_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Se9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730380Se9 extends AbstractC730290Se0 implements InterfaceC1771430w5a {
    public final Function1<C730400SeB, Boolean> LJIIIIZZ;
    public final Map<String, C734640Sl1> LJIIIZ = new ConcurrentHashMap();
    public final ArrayList<NLETrackSlot> LJIIJ = new ArrayList<>();
    public final C730260Sdx LJIIJJI;

    @Override // X.AbstractC730290Se0, X.InterfaceC730360Se7
    public final CoordinateRotateMode LJIIJ() {
        return CoordinateRotateMode.CLOCKWISE;
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730360Se7
    public final CoordinateYTypeEnum LJIILIIL() {
        return CoordinateYTypeEnum.UP;
    }

    @Override // X.InterfaceC1771430w5a
    public final void LJIILL(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        C730260Sdx c730260Sdx = this.LJIIJJI;
        c730260Sdx.getClass();
        c730260Sdx.LJIIZILJ = rect;
    }

    @Override // X.InterfaceC1771430w5a
    public final void setVisibility(int i) {
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout == null) {
            return;
        }
        LJJIIJ(frameLayout).setVisibility(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C730380Se9(Function1<? super C730400SeB, Boolean> function1) {
        this.LJIIIIZZ = function1;
        C730260Sdx c730260Sdx = new C730260Sdx();
        this.LJIIJJI = c730260Sdx;
        this.LJFF = c730260Sdx;
    }

    public static FrameLayout LJJIIJ(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._0ca_res_0x7f0aabc1);
        if (frameLayout2 == null) {
            FrameLayout frameLayout3 = new FrameLayout(frameLayout.getContext());
            frameLayout.addView(frameLayout3, new FrameLayout.LayoutParams(-1, -1, 17));
            frameLayout3.setId(R.id._0ca_res_0x7f0aabc1);
            SceneContextHookUtil.setViewInvokePoint(frameLayout3, "com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerMaterial.getContainer()");
            return frameLayout3;
        }
        return frameLayout2;
    }

    @Override // X.InterfaceC730200Sdr
    public final Pair<Float, Float> LJII(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (((View) ((ConcurrentHashMap) this.LJIIIZ).get(slot.getUUID())) != null) {
            return new Pair<>(Float.valueOf(r4.getWidth() / slot.LJIIJ()), Float.valueOf(r4.getHeight() / slot.LJIIJ()));
        }
        return new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.bytedance.ies.nle.editor_jni.NLETrackSlot r9) {
        /*
            r8 = this;
            kotlin.jvm.functions.Function1<X.0SeB, java.lang.Boolean> r3 = r8.LJIIIIZZ
            if (r3 == 0) goto Lb7
            X.0SeB r2 = new X.0SeB
            r0 = 2047(0x7ff, float:2.868E-42)
            r7 = 0
            r2.<init>(r7, r0)
            int r0 = X.C730390SeA.LIZJ(r9)
            r2.LJ = r0
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "text_bg_mode"
            java.lang.String r0 = r9.getExtra(r0)
            if (r0 == 0) goto Lb8
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L2b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L2b
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2b
            goto L3e
        L2b:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r1 = "c.s.a.u.aw.clo.ru.tex34.NLEExtKt"
            java.lang.String r0 = "getTextBgMode"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r4)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r1)
        L3e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L45
            r7 = r1
        L45:
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto Lb8
            int r0 = r7.intValue()
        L4d:
            r2.LIZ = r0
            int r0 = X.C730390SeA.LIZIZ(r9)
            r2.LIZIZ = r0
            java.lang.String r0 = "text_content"
            java.lang.String r0 = r9.getExtra(r0)
            java.lang.String r1 = ""
            if (r0 != 0) goto L60
            r0 = r1
        L60:
            r2.LIZJ = r0
            java.lang.String r0 = "text_content_list"
            java.lang.String r0 = r9.getExtra(r0)
            if (r0 == 0) goto L6b
            r1 = r0
        L6b:
            r2.LIZLLL = r1
            java.lang.String r0 = r9.getUUID()
            r2.LJII = r0
            int r0 = X.C730390SeA.LJFF(r9)
            float r0 = (float) r0
            r2.LJI = r0
            X.0SeD r1 = new X.0SeD
            java.lang.String r0 = "font_file_name"
            java.lang.String r0 = r9.getExtra(r0)
            r1.<init>(r0)
            r2.LJFF = r1
            int r0 = X.C730390SeA.LJ(r9)
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r1 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.getFillMode(r0)
            java.lang.String r0 = "getFillMode(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.LJIIJ = r1
            java.lang.Object r0 = r3.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto Lb7
            java.util.Map<java.lang.String, X.0Sl1> r1 = r8.LJIIIZ
            java.lang.String r0 = r9.getUUID()
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Lb7
            r0 = 4
            r1.setVisibility(r0)
        Lb7:
            return
        Lb8:
            r0 = -1
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C730380Se9.LJJIIJZLJL(com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730200Sdr
    public final void LIZIZ(NLEModel nleModel) {
        PreviewPanelViewModel previewPanelViewModel;
        MutableLiveData<Pair<Float, Float>> mutableLiveData;
        Pair<Float, Float> pairCl1;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        super.LIZIZ(nleModel);
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 != null && (previewPanelViewModel = this.LIZLLL) != null && (mutableLiveData = previewPanelViewModel.d) != null && mutableLiveData.getValue() != null) {
            this.LJIIJ.clear();
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.STICKER) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    Intrinsics.checkNotNull(next2);
                    if (C721520SBv.LJIJ(next2)) {
                        this.LJIIJ.add(next2);
                    }
                }
            }
            if (this.LJIIJ.isEmpty() && ((ConcurrentHashMap) this.LJIIIZ).isEmpty()) {
                return;
            }
            if (this.LJIIJ.isEmpty()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJJIIJ(frameLayout2));
                ((ConcurrentHashMap) this.LJIIIZ).clear();
                return;
            }
            PreviewPanelViewModel previewPanelViewModel2 = this.LIZLLL;
            if (previewPanelViewModel2 != null && (pairCl1 = previewPanelViewModel2.cl1(frameLayout2)) != null) {
                ArrayList<NLETrackSlot> arrayList2 = this.LJIIJ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator<NLETrackSlot> it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(it4.next().getUUID());
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LJIIIZ;
                ArrayList arrayList4 = new ArrayList(concurrentHashMap.size());
                Iterator it5 = concurrentHashMap.entrySet().iterator();
                while (it5.hasNext()) {
                    arrayList4.add(((Map.Entry) it5.next()).getKey());
                }
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    Object next3 = it6.next();
                    if (!arrayList3.contains(next3) && (frameLayout = this.LIZJ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(LJJIIJ(frameLayout), (View) ((ConcurrentHashMap) this.LJIIIZ).get(next3));
                        ((ConcurrentHashMap) this.LJIIIZ).remove(next3);
                    }
                }
                if (this.LJIIJ.size() > ((ConcurrentHashMap) this.LJIIIZ).size()) {
                    ArrayList<NLETrackSlot> arrayList5 = this.LJIIJ;
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<NLETrackSlot> it7 = arrayList5.iterator();
                    while (it7.hasNext()) {
                        NLETrackSlot next4 = it7.next();
                        if (((ConcurrentHashMap) this.LJIIIZ).get(next4.getUUID()) == null) {
                            arrayList6.add(next4);
                        }
                    }
                    Iterator it8 = arrayList6.iterator();
                    while (it8.hasNext()) {
                        NLETrackSlot nLETrackSlot = (NLETrackSlot) it8.next();
                        FragmentActivity fragmentActivity = this.LIZ;
                        if (fragmentActivity != null) {
                            C734640Sl1 c734640Sl1 = new C734640Sl1(fragmentActivity);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c734640Sl1, layoutParams);
                            String uuid = nLETrackSlot.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                            FrameLayout frameLayout3 = this.LIZJ;
                            if (frameLayout3 != null) {
                                LJJIIJ(frameLayout3).addView(c734640Sl1);
                                ((ConcurrentHashMap) this.LJIIIZ).put(uuid, c734640Sl1);
                            }
                            ThreadExtensionKt.LIZLLL(0L, new ALambdaS1S0200002_17(c734640Sl1, nLETrackSlot, pairCl1.getFirst().floatValue(), pairCl1.getSecond().floatValue(), 0));
                        } else {
                            return;
                        }
                    }
                    return;
                }
                if (this.LJIIJ.size() == ((ConcurrentHashMap) this.LJIIIZ).size()) {
                    Iterator<NLETrackSlot> it9 = this.LJIIJ.iterator();
                    while (it9.hasNext()) {
                        NLETrackSlot next5 = it9.next();
                        C734640Sl1 c734640Sl12 = (C734640Sl1) ((ConcurrentHashMap) this.LJIIIZ).get(next5.getUUID());
                        if (c734640Sl12 != null) {
                            ThreadExtensionKt.LIZLLL(0L, new ALambdaS1S0200002_17(c734640Sl12, next5, pairCl1.getFirst().floatValue(), pairCl1.getSecond().floatValue(), 0));
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1771430w5a
    public final void LJFF(Function0<Unit> onScaleBegin, Function1<? super Float, Unit> onScaleEnd) {
        Intrinsics.checkNotNullParameter(onScaleBegin, "onScaleBegin");
        Intrinsics.checkNotNullParameter(onScaleEnd, "onScaleEnd");
        C730260Sdx c730260Sdx = this.LJIIJJI;
        c730260Sdx.getClass();
        c730260Sdx.LJJI = onScaleBegin;
        c730260Sdx.LJJIFFI = onScaleEnd;
    }

    @Override // X.InterfaceC730200Sdr
    public final boolean LJIIIIZZ(NLETrack track, NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (track.LJJLJ() == NLETrackType.STICKER && C721520SBv.LJIJ(slot)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1771430w5a
    public final void LJI(Function0<Unit> onMoveBegin, Function1<? super Boolean, Unit> onMoveEnd, Function1<? super Boolean, Unit> onStateChange) {
        Intrinsics.checkNotNullParameter(onMoveBegin, "onMoveBegin");
        Intrinsics.checkNotNullParameter(onMoveEnd, "onMoveEnd");
        Intrinsics.checkNotNullParameter(onStateChange, "onStateChange");
        C730260Sdx c730260Sdx = this.LJIIJJI;
        c730260Sdx.getClass();
        c730260Sdx.LJIL = onMoveBegin;
        c730260Sdx.LJIJJ = onStateChange;
        c730260Sdx.LJJ = onMoveEnd;
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    public final boolean LJIIJJI(NLETrack track, NLETrackSlot slot, MotionEvent e) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(e, "e");
        LJJIIJZLJL(slot);
        return true;
    }

    @Override // X.AbstractC730290Se0, X.InterfaceC730350Se6
    public final boolean LJIJI(NLETrack track, NLETrackSlot slot, MotionEvent e) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(e, "e");
        LJJIIJZLJL(slot);
        return true;
    }

    @Override // X.InterfaceC1771430w5a
    public final Bitmap LJIIZILJ(Integer num, Integer num2, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int width;
        int height;
        if (z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.LIZJ;
        } else {
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._0ca_res_0x7f0aabc1);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return null;
        }
        if (num != null) {
            width = num.intValue();
        } else {
            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
        }
        if (num2 != null) {
            height = num2.intValue();
        } else {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
        if (width <= 0 || height <= 0) {
            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), Bitmap.Config.ARGB_8888);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            try {
                int width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                int height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                if (width2 == width && height2 == height) {
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                Matrix matrix = new Matrix();
                matrix.postScale(width / width2, height / height2);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, width2, height2, matrix, true);
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.mom14", "gebit", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.ru.tex34.mom14", "gebit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0SeE] */
    @Override // X.AbstractC730290Se0, X.InterfaceC730200Sdr
    public final void LJJ(final NLETrack track, final NLETrackSlot slot, final int i) {
        ViewTreeObserver viewTreeObserver;
        NLETrackSlot next;
        NLEEditor nLEEditor;
        MutableLiveData<NLEModel> mutableLiveData;
        NLEModel value;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        View view = (View) ((ConcurrentHashMap) this.LJIIIZ).get(slot.getUUID());
        if (view != null) {
            view.setVisibility(0);
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                FrameLayout frameLayoutLJJIIJ = LJJIIJ(frameLayout);
                if (frameLayoutLJJIIJ.indexOfChild(view) != frameLayoutLJJIIJ.getChildCount() - 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLJJIIJ, view);
                    frameLayoutLJJIIJ.addView(view);
                    ArrayList<NLETrackSlot> arrayList = this.LJIIJ;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator<NLETrackSlot> it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Integer.valueOf(it.next().LIZJ()));
                    }
                    Iterator it2 = arrayList2.iterator();
                    NLETrack nLETrack = null;
                    if (it2.hasNext()) {
                        Integer numValueOf = Integer.valueOf(((Number) it2.next()).intValue());
                        while (it2.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf(((Number) it2.next()).intValue());
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            Iterator<NLETrackSlot> it3 = this.LJIIJ.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (next.LIZJ() == iIntValue) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            NLETrackSlot nLETrackSlot = next;
                            if (nLETrackSlot != null) {
                                nLETrackSlot.LJJIIJ(slot.LIZJ());
                            }
                            PreviewPanelViewModel previewPanelViewModel = this.LIZLLL;
                            if (previewPanelViewModel != null && (mutableLiveData = previewPanelViewModel.a) != null && (value = mutableLiveData.getValue()) != null && (arrayListLJJLIIIJL = value.LJJLIIIJL()) != null) {
                                Iterator<NLETrack> it4 = arrayListLJJLIIIJL.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    NLETrack next2 = it4.next();
                                    if (next2.LIZJ() == iIntValue - 1) {
                                        nLETrack = next2;
                                        break;
                                    }
                                }
                                NLETrack nLETrack2 = nLETrack;
                                if (nLETrack2 != null) {
                                    nLETrack2.LJJIIJ(track.LIZJ());
                                }
                            }
                            slot.LJJIIJ(iIntValue);
                            track.LJJIIJ(iIntValue - 1);
                            PreviewPanelViewModel previewPanelViewModel2 = this.LIZLLL;
                            if (previewPanelViewModel2 != null && (nLEEditor = previewPanelViewModel2.k) != null) {
                                nLEEditor.LIZJ();
                            }
                        }
                    }
                }
            }
        }
        View view2 = (View) ((ConcurrentHashMap) this.LJIIIZ).get(slot.getUUID());
        if (view2 == null || view2.getMeasuredWidth() != 0) {
            View view3 = (View) ((ConcurrentHashMap) this.LJIIIZ).get(slot.getUUID());
            if (view3 == null || view3.getMeasuredHeight() != 0) {
                super.LJJ(track, slot, i);
                return;
            }
        }
        String uuid = slot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        final ?? r3 = new Runnable() { // from class: X.0SeE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0Se0*/.LJJ(track, slot, i);
            }
        };
        final C734640Sl1 c734640Sl1 = (C734640Sl1) ((ConcurrentHashMap) this.LJIIIZ).get(uuid);
        if (c734640Sl1 != null && (viewTreeObserver = c734640Sl1.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0SeC
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    r3.run();
                    ViewTreeObserver viewTreeObserver2 = c734640Sl1.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC730290Se0, X.InterfaceC730200Sdr
    public final void LJIILJJIL(Fragment fragment, FragmentActivity activity, CommonGestureLayout viewParent, PreviewPanelViewModel previewPanelViewModel) {
        MutableLiveData<Pair<Float, Float>> mutableLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        super.LJIILJJIL(fragment, activity, viewParent, previewPanelViewModel);
        if (fragment == null) {
            fragment = activity;
        }
        PreviewPanelViewModel previewPanelViewModel2 = this.LIZLLL;
        if (previewPanelViewModel2 != null && (mutableLiveData = previewPanelViewModel2.d) != null) {
            mutableLiveData.observe(fragment, new C1168804ax(new ALambdaS901S0100000_17(this, 29)));
        }
    }
}
