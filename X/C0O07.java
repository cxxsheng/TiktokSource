package X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.widget.AspectRatioFrameLayout;
import com.bytedance.android.ec.window.base.dynamicview.renderer.RenderManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0O07, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O07 extends RenderManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O07(List<C0O0G<? extends View, ? extends C0O0J>> renderers, final C0O06 c0o06) {
        super(renderers);
        Intrinsics.checkNotNullParameter(renderers, "renderers");
        ArrayList arrayList = (ArrayList) renderers;
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new C0O0G[]{new C0O0G<C040Q, C0O0P>() { // from class: X.0O0O
            @Override // X.C0O0G
            public final C0O0J LIZLLL(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                return LIZ(jsonString);
            }

            @Override // X.C0O0G
            public final void LIZJ(View view) {
                TextView v = (TextView) view;
                Intrinsics.checkNotNullParameter(v, "v");
                v.setText("");
                v.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            }

            @Override // X.C0O0G
            public final void LIZIZ(View view, C0O0J c0o0j) {
                Integer numValueOf;
                AppCompatTextView v = (AppCompatTextView) view;
                C0O0P vo = (C0O0P) c0o0j;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(vo, "vo");
                String strLJI = vo.LJI();
                if (strLJI == null) {
                    strLJI = "";
                }
                v.setText(strLJI);
                String strLIZJ = vo.LIZJ();
                if (!C337620D5h.LIZJ(strLIZJ)) {
                    strLIZJ = null;
                }
                if (strLIZJ == null && !C0O03.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fontColor is null or empty, using default color: ");
                    CharsKt.checkRadix(16);
                    String string = Integer.toString(-15329245, 16);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append(string);
                    StringBuilderCache.release(sb);
                }
                ECColorUtils.INSTANCE.getClass();
                v.setTextColor(ECColorUtils.LIZ(strLIZJ, -15329245));
                Float fLIZLLL = vo.LIZLLL();
                if (fLIZLLL == null) {
                    boolean z = C0O03.LIZ;
                } else {
                    v.setTextSize(1, fLIZLLL.floatValue());
                }
                Float fLJ = vo.LJ();
                if (fLJ != null && (numValueOf = Integer.valueOf((int) fLJ.floatValue())) != null) {
                    C048J.LIZJ(v, Integer.valueOf(numValueOf.intValue()));
                } else if (C0O03.LIZ) {
                }
                Integer numLJFF = vo.LJFF();
                if (numLJFF != null) {
                    v.setMaxLines(numLJFF.intValue());
                }
            }
        }, new C0O0G<SimpleDraweeView, C616140NzN>() { // from class: X.0NzM
            public static final Map<String, Integer> LJ = new LinkedHashMap();

            @Override // X.C0O0G
            public final void LIZJ(View view) {
                SimpleDraweeView v = (SimpleDraweeView) view;
                Intrinsics.checkNotNullParameter(v, "v");
                v.setImageRequest(null);
            }

            @Override // X.C0O0G
            public final C0O0J LIZLLL(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                return LIZ(jsonString);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
            @Override // X.C0O0G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(android.view.View r12, X.C0O0J r13) {
                /*
                    r11 = this;
                    r4 = r12
                    com.facebook.drawee.view.SimpleDraweeView r4 = (com.facebook.drawee.view.SimpleDraweeView) r4
                    X.0NzN r13 = (X.C616140NzN) r13
                    java.lang.String r0 = "v"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "vo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r3 = r13.LIZJ()
                    r2 = 0
                    if (r3 == 0) goto L86
                    boolean r0 = kotlin.text.StringsKt.isBlank(r3)
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 != r1) goto L86
                L1f:
                    r6 = 0
                    if (r1 == 0) goto L45
                    if (r3 == 0) goto L7c
                    java.util.Map<java.lang.String, java.lang.Integer> r1 = X.C616130NzM.LJ
                    r0 = r1
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r0 = r0.get(r3)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto L6b
                    int r2 = r0.intValue()
                L35:
                    if (r2 == 0) goto L7c
                    com.facebook.drawee.interfaces.DraweeHierarchy r1 = r4.getHierarchy()
                    com.facebook.drawee.generic.GenericDraweeHierarchy r1 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r1
                    android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
                    r0.<init>(r2)
                    r1.setPlaceholderImage(r0)
                L45:
                    X.0Ni4<com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType> r0 = com.bytedance.android.window.shop.home.tab.common.WindowConstDef.LIZ
                    kotlin.Lazy r0 = com.bytedance.android.window.shop.home.tab.common.WindowConstDef.LJIIL
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L88
                    int r0 = X.C597630NPi.LIZJ()
                    if (r0 != 0) goto L88
                    java.util.List r0 = r13.LIZLLL()
                    if (r0 == 0) goto L67
                    java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    java.lang.String r6 = (java.lang.String) r6
                L67:
                    r4.setImageURI(r6)
                    return
                L6b:
                    com.bytedance.android.ec.core.utils.ECColorUtils r0 = com.bytedance.android.ec.core.utils.ECColorUtils.INSTANCE
                    r0.getClass()
                    int r2 = com.bytedance.android.ec.core.utils.ECColorUtils.LIZ(r3, r2)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    r1.put(r3, r0)
                    goto L35
                L7c:
                    com.facebook.drawee.interfaces.DraweeHierarchy r0 = r4.getHierarchy()
                    com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
                    r0.setPlaceholderImage(r6)
                    goto L45
                L86:
                    r1 = 0
                    goto L1f
                L88:
                    java.util.List r5 = r13.LIZLLL()
                    r7 = r6
                    r8 = r6
                    r9 = r6
                    r10 = r6
                    com.bytedance.android.ec.core.imagex.ImageHelper.LIZJ(r4, r5, r6, r7, r8, r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C616130NzM.LIZIZ(android.view.View, X.0O0J):void");
            }
        }, new C0O0G<C1060003yV, C0O0Q>() { // from class: X.0O0N
            public static final Map<String, GradientDrawable.Orientation> LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("left_right", GradientDrawable.Orientation.LEFT_RIGHT), TuplesKt.to("tl_br", GradientDrawable.Orientation.TL_BR), TuplesKt.to("top_bottom", GradientDrawable.Orientation.TOP_BOTTOM), TuplesKt.to("tr_bl", GradientDrawable.Orientation.TR_BL), TuplesKt.to("right_left", GradientDrawable.Orientation.RIGHT_LEFT), TuplesKt.to("br_tl", GradientDrawable.Orientation.BR_TL), TuplesKt.to("bottom_top", GradientDrawable.Orientation.BOTTOM_TOP), TuplesKt.to("bl_tr", GradientDrawable.Orientation.BL_TR));

            @Override // X.C0O0G
            public final void LIZJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                int i = C612510NtW.LIZ;
                v.setBackground(null);
            }

            @Override // X.C0O0G
            public final C0O0J LIZLLL(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                return LIZ(jsonString);
            }

            @Override // X.C0O0G
            public final void LIZIZ(View v, C0O0J c0o0j) {
                float dpFloat;
                C0O0Q vo = (C0O0Q) c0o0j;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(vo, "vo");
                GradientDrawable gradientDrawable = new GradientDrawable();
                List<String> listLIZJ = vo.LIZJ();
                if (listLIZJ != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : listLIZJ) {
                        ECColorUtils.INSTANCE.getClass();
                        Integer numLIZIZ = ECColorUtils.LIZIZ(str);
                        if (numLIZIZ != null) {
                            arrayList2.add(numLIZIZ);
                        }
                    }
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        if (arrayList2.size() > 1) {
                            C612510NtW.LJ(gradientDrawable, CollectionsKt___CollectionsKt.toIntArray(arrayList2));
                        } else {
                            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList2, 0);
                            if (num != null) {
                                gradientDrawable.setColor(num.intValue());
                            }
                        }
                        GradientDrawable.Orientation orientation = LJ.get(vo.LIZLLL());
                        if (orientation == null) {
                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                        }
                        C612510NtW.LJFF(gradientDrawable, orientation);
                        List<Float> listLJ = vo.LJ();
                        if (listLJ == null) {
                            listLJ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        float dpFloat2 = 0.0f;
                        if (listLJ.size() == 4) {
                            float[] fArr = new float[8];
                            int i = 0;
                            do {
                                Number number = (Number) CollectionsKt___CollectionsKt.getOrNull(listLJ, i / 2);
                                if (number != null) {
                                    dpFloat = DimensUtilKt.getDpFloat(number);
                                } else {
                                    dpFloat = 0.0f;
                                }
                                fArr[i] = dpFloat;
                                i++;
                            } while (i < 8);
                            gradientDrawable.setCornerRadii(fArr);
                        }
                        if (listLJ.size() == 1) {
                            Number number2 = (Number) CollectionsKt___CollectionsKt.getOrNull(listLJ, 0);
                            if (number2 != null) {
                                dpFloat2 = DimensUtilKt.getDpFloat(number2);
                            }
                            gradientDrawable.setCornerRadius(dpFloat2);
                        }
                        v.setBackground(gradientDrawable);
                    }
                }
            }
        }}));
        arrayList.add(new C0O0G<AspectRatioFrameLayout, C0O0C>() { // from class: X.0O0A
            @Override // X.C0O0G
            public final void LIZJ(View view) {
                AspectRatioFrameLayout v = (AspectRatioFrameLayout) view;
                Intrinsics.checkNotNullParameter(v, "v");
                v.setRatio(1.0f);
            }

            @Override // X.C0O0G
            public final C0O0J LIZLLL(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                return LIZ(jsonString);
            }

            @Override // X.C0O0G
            public final void LIZIZ(View view, C0O0J c0o0j) {
                float fFloatValue;
                AspectRatioFrameLayout v = (AspectRatioFrameLayout) view;
                C0O0C vo = (C0O0C) c0o0j;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(vo, "vo");
                Float fLIZJ = vo.LIZJ();
                if (fLIZJ != null) {
                    fFloatValue = fLIZJ.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                v.setRatio(1.0f / fFloatValue);
            }
        });
        arrayList.add(new C0O0G<C1057003y1, C0O08>(this, c0o06) { // from class: X.0O05
            public final RenderManager LIZLLL;
            public final C0O06 LJ;

            @Override // X.C0O0G
            public final C0O0J LIZLLL(String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                return LIZ(jsonString);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0O0G
            public final void LIZJ(View view) {
                View childAt;
                ViewGroup v = (ViewGroup) view;
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.LJ != null && v.getChildCount() != 0 && (childAt = v.getChildAt(0)) != null) {
                    Object tag = childAt.getTag(R.id.g56);
                    if ((tag instanceof String) && tag != null) {
                        C0O06 c0o062 = this.LJ;
                        c0o062.getClass();
                        if (c0o062.a.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                            LinkedList<View> linkedList = c0o062.b.get(tag);
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                                c0o062.b.put(tag, linkedList);
                            }
                            linkedList.add(childAt);
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(v);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1057003y1.class, C0O08.class, "dynamic_view");
                Intrinsics.checkNotNullParameter(this, "renderMgr");
                this.LIZLLL = this;
                this.LJ = c0o06;
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.C0O0G
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(android.view.View r12, X.C0O0J r13) {
                /*
                    r11 = this;
                    android.view.ViewGroup r12 = (android.view.ViewGroup) r12
                    X.0O08 r13 = (X.C0O08) r13
                    java.lang.String r7 = "1"
                    java.lang.String r6 = "java/lang/Exception"
                    java.lang.String r3 = "c.b.a.e.wi.ba.dyn8.ren1.im.dyn17"
                    java.lang.String r0 = "v"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "vo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache r0 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.a     // Catch: java.lang.Exception -> Ld5
                    java.lang.String r0 = r13.LIZLLL()     // Catch: java.lang.Exception -> Ld5
                    X.0O1n r8 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.LIZJ(r0)     // Catch: java.lang.Exception -> Ld5
                    if (r8 != 0) goto L2b
                    java.lang.String r0 = r13.LIZJ()     // Catch: java.lang.Exception -> Ld5
                    com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup r8 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.LIZIZ(r0)     // Catch: java.lang.Exception -> Ld5
                    if (r8 != 0) goto L2b
                    return
                L2b:
                    java.util.Map r0 = r13.LJ()
                    if (r0 == 0) goto Lde
                    X.0O0D r4 = X.C614910NxO.LIZ(r0)
                    if (r4 == 0) goto Lde
                    android.content.Context r9 = r12.getContext()
                    java.lang.String r0 = "getContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
                    java.lang.String r2 = r13.LIZLLL()
                    X.0O06 r10 = r11.LJ
                    if (r10 == 0) goto La1
                    if (r2 != 0) goto L9f
                    java.lang.String r5 = ""
                L4c:
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.LinkedList<android.view.View>> r0 = r10.b
                    java.lang.Object r1 = r0.get(r5)
                    java.util.LinkedList r1 = (java.util.LinkedList) r1
                    if (r1 != 0) goto L60
                    java.util.LinkedList r1 = new java.util.LinkedList
                    r1.<init>()
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.LinkedList<android.view.View>> r0 = r10.b
                    r0.put(r5, r1)
                L60:
                    boolean r0 = r1.isEmpty()
                    if (r0 != 0) goto La1
                    java.lang.Object r5 = r1.remove()
                    android.view.View r5 = (android.view.View) r5
                    if (r5 == 0) goto La1
                    boolean r0 = X.C0O03.LIZ
                    if (r0 != 0) goto L81
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "cache hit for layout template "
                    r1.append(r0)
                    r1.append(r2)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                L81:
                    X.0O1Z r3 = r8.LIZJ
                    android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
                    int r1 = r3.LIZ
                    int r0 = r3.LIZIZ
                    r2.<init>(r1, r0)
                    android.graphics.Rect r0 = r3.LJFF
                    X.C0O0M.LIZIZ(r0, r2)
                    r12.addView(r5, r2)
                    com.bytedance.android.ec.window.base.dynamicview.renderer.RenderManager r1 = r11.LIZLLL
                    X.0Nzs r0 = new X.0Nzs
                    r0.<init>(r5)
                    r1.LIZIZ(r0, r4)
                    return
                L9f:
                    r5 = r2
                    goto L4c
                La1:
                    com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache r0 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.a     // Catch: java.lang.Exception -> Lcb
                    X.0O1n r1 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.LIZJ(r2)     // Catch: java.lang.Exception -> Lcb
                    if (r1 != 0) goto Lb4
                    java.lang.String r0 = r13.LIZJ()     // Catch: java.lang.Exception -> Lcb
                    com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup r1 = com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache.LIZIZ(r0)     // Catch: java.lang.Exception -> Lcb
                    if (r1 != 0) goto Lb4
                    goto Lca
                Lb4:
                    r0 = 0
                    android.view.View r5 = r1.LIZLLL(r9, r0)
                    if (r2 == 0) goto Lc7
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    r0 = 2131374599(0x7f0a3207, float:1.8369322E38)
                    r5.setTag(r0, r2)
                    goto L81
                Lc7:
                    if (r5 != 0) goto L81
                    return
                Lca:
                    return
                Lcb:
                    r1 = move-exception
                    java.lang.String r0 = "makdyv"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r6, r7)
                    com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
                    return
                Ld5:
                    r1 = move-exception
                    java.lang.String r0 = "ren"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r6, r7)
                    com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r1)
                Lde:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0O05.LIZIZ(android.view.View, X.0O0J):void");
            }
        });
    }
}
