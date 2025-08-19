package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpTransformContext;
import io.github.alexzhirkevich.compottie.internal.effects.LayerEffect;
import io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC369960EVr implements C0EWV, C0EWA<C0EUM> {
    @Override // X.C0EWA
    public final C0EWV LIZIZ(String str, List<? extends C0EWV> list) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2129294769:
                if (!str.equals("startTime")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVq
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        C0EV2 s = (C0EV2) obj4;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(s, "s");
                        Float startTime = withContext.getStartTime();
                        if (startTime != null) {
                            return Float.valueOf(startTime.floatValue() / s.LIZ.LIZ.LIZ);
                        }
                        return C370390EXi.LIZ;
                    }
                });
            case -1609594047:
                if (!str.equals("enabled")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVl
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        C0EV2 s = (C0EV2) obj4;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(s, "s");
                        return Boolean.valueOf(!withContext.LJIJ(s));
                    }
                });
            case -1422950650:
                if (!str.equals("active")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVk
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        C0EV2 s = (C0EV2) obj4;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(s, "s");
                        return Boolean.valueOf(withContext.LJFF(s));
                    }
                });
            case -1306084975:
                if (!str.equals("effect")) {
                    return null;
                }
                C370400EXj.LIZ(1, str, list);
                final C0EWV c0ewvLIZ = C0EXC.LIZ(0, list);
                return new AbstractC369930EVo(this, c0ewvLIZ) { // from class: X.0EVH
                    public final C0EWV LIZ;
                    public final C0EWV LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(this, "layer");
                        Intrinsics.checkNotNullParameter(c0ewvLIZ, "nameOrIndex");
                        this.LIZ = this;
                        this.LIZIZ = c0ewvLIZ;
                    }

                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = this.LIZ.LIZ(property, context, state);
                        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.layers.Layer");
                        C0EUM layer = (C0EUM) objLIZ;
                        Object nameOrIndex = this.LIZIZ.LIZ(property, context, state);
                        Intrinsics.checkNotNullParameter(layer, "layer");
                        Intrinsics.checkNotNullParameter(nameOrIndex, "nameOrIndex");
                        int i = 0;
                        if (nameOrIndex instanceof String) {
                            List<LayerEffect> effects = layer.getEffects();
                            int size = effects.size();
                            while (true) {
                                if (i >= size) {
                                    break;
                                }
                                LayerEffect layerEffect = effects.get(i);
                                if (Intrinsics.areEqual(layerEffect.LJ(), nameOrIndex)) {
                                    if (layerEffect != null) {
                                        return layerEffect;
                                    }
                                } else {
                                    i++;
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Effect with name ");
                            sb.append((String) nameOrIndex);
                            sb.append(" wasn't found for layer ");
                            sb.append(layer.getName());
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                        if (nameOrIndex instanceof Number) {
                            List<LayerEffect> effects2 = layer.getEffects();
                            int size2 = effects2.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size2) {
                                    break;
                                }
                                LayerEffect layerEffect2 = effects2.get(i2);
                                Integer numLIZLLL = layerEffect2.LIZLLL();
                                int iIntValue = ((Number) nameOrIndex).intValue();
                                if (numLIZLLL != null && numLIZLLL.intValue() == iIntValue) {
                                    if (layerEffect2 != null) {
                                        return layerEffect2;
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Effect with index ");
                            sb2.append(nameOrIndex);
                            sb2.append(" wasn't found for layer ");
                            sb2.append(layer.getName());
                            String strRelease2 = StringBuilderCache.release(sb2);
                            strRelease2.toString();
                            throw new IllegalStateException(strRelease2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("effect(.) argument must be number|string bug got ");
                        sb3.append(nameOrIndex);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        strRelease3.toString();
                        throw new IllegalStateException(strRelease3);
                    }
                };
            case -1267206133:
                if (!str.equals("opacity")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW3
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        final C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return new C0EW0(new C0EWV() { // from class: X.0EVc
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
                                C0EUM c0eum = withContext;
                                Intrinsics.checkNotNullParameter(c0et8, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ex9, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ev2, "<unused var>");
                                return c0eum.LJIIZILJ().LJIIL;
                            }
                        });
                    }
                });
            case -1245162023:
                if (!str.equals("fromComp")) {
                    return null;
                }
                C370400EXj.LIZIZ(str, list);
                C0EWV c0ewvLIZIZ = C0EXC.LIZIZ(list, 0, "point");
                Intrinsics.checkNotNull(c0ewvLIZIZ);
                return new C0EVR(this, c0ewvLIZIZ, C0EXC.LIZIZ(list, 1, "t"), true);
            case -1162153513:
                if (!str.equals("toWorld")) {
                    return null;
                }
                C370400EXj.LIZIZ(str, list);
                C0EWV c0ewvLIZIZ2 = C0EXC.LIZIZ(list, 0, "point");
                Intrinsics.checkNotNull(c0ewvLIZIZ2);
                return new C0EVS(this, c0ewvLIZIZ2, C0EXC.LIZIZ(list, 1, "t"), false);
            case -995424086:
                if (!str.equals("parent")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW6
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        C0EUM c0eumLJIILJJIL = withContext.LJIILJJIL();
                        if (c0eumLJIILJJIL == null) {
                            return C370390EXi.LIZ;
                        }
                        return c0eumLJIILJJIL;
                    }
                });
            case -896505829:
                if (!str.equals("source")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVx
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        if (withContext instanceof PrecompositionLayer) {
                            return ((PrecompositionLayer) withContext).LJJJJI;
                        }
                        return C370390EXi.LIZ;
                    }
                });
            case -877663457:
                if (!str.equals("sourceRectAtTime")) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" for Layer is not yet supported");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            case -869368790:
                if (!str.equals("toComp")) {
                    return null;
                }
                C370400EXj.LIZ(1, str, list);
                C0EWV c0ewvLIZIZ3 = C0EXC.LIZIZ(list, 0, "point");
                Intrinsics.checkNotNull(c0ewvLIZIZ3);
                return new C0EVR(this, c0ewvLIZIZ3, C0EXC.LIZIZ(list, 1, "t"), false);
            case -375673884:
                if (!str.equals("hasParent")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW7
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        boolean z;
                        C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        if (withContext.LJIILJJIL() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                });
            case -88650116:
                if (!str.equals("audioActive")) {
                    return null;
                }
                return C0EWS.LIZ(Boolean.FALSE);
            case -40300674:
                if (!str.equals("rotation")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVz
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        final C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return new C0EW0(new C0EWV() { // from class: X.0EVd
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
                                C0EUM c0eum = withContext;
                                Intrinsics.checkNotNullParameter(c0et8, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ex9, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ev2, "<unused var>");
                                return c0eum.LJIIZILJ().LJIIIIZZ;
                            }
                        });
                    }
                });
            case 3373707:
                if (!str.equals("name")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW5
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUG withContext = (C0EUG) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        String name = withContext.getName();
                        if (name == null) {
                            return C370390EXi.LIZ;
                        }
                        return name;
                    }
                });
            case 24214396:
                if (!str.equals("timeRemap")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW4
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        final C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return new C0EW0(new C0EWV() { // from class: X.0EVw
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
                                PrecompositionLayer precompositionLayer;
                                AnimatedNumber animatedNumber;
                                C0EUM c0eum = withContext;
                                Intrinsics.checkNotNullParameter(c0et8, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ex9, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ev2, "<unused var>");
                                if (!(c0eum instanceof PrecompositionLayer) || (precompositionLayer = (PrecompositionLayer) c0eum) == null || (animatedNumber = precompositionLayer.LJJII) == null) {
                                    return C370390EXi.LIZ;
                                }
                                return animatedNumber;
                            }
                        });
                    }
                });
            case 40441570:
                if (!str.equals("outPoint")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVt
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        C0EV2 s = (C0EV2) obj4;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(s, "s");
                        Float fLJIIJJI = withContext.LJIIJJI();
                        if (fLJIIJJI != null) {
                            return Float.valueOf(fLJIIJJI.floatValue() / s.LIZ.LIZ.LIZ);
                        }
                        return C370390EXi.LIZ;
                    }
                });
            case 73158152:
                if (!str.equals("fromWorld")) {
                    return null;
                }
                C370400EXj.LIZ(1, str, list);
                C0EWV c0ewvLIZIZ4 = C0EXC.LIZIZ(list, 0, "point");
                Intrinsics.checkNotNull(c0ewvLIZIZ4);
                return new C0EVS(this, c0ewvLIZIZ4, C0EXC.LIZIZ(list, 1, "t"), true);
            case 100346066:
                if (!str.equals("index")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVy
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        Integer index = withContext.getIndex();
                        if (index == null) {
                            return C370390EXi.LIZ;
                        }
                        return index;
                    }
                });
            case 109250890:
                if (!str.equals("scale")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW2
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        final C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return new C0EW0(new C0EWV() { // from class: X.0EVb
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
                                C0EUM c0eum = withContext;
                                Intrinsics.checkNotNullParameter(c0et8, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ex9, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ev2, "<unused var>");
                                return c0eum.LJIIZILJ().LJII;
                            }
                        });
                    }
                });
            case 113158492:
                if (!str.equals("hasAudio")) {
                    return null;
                }
                return C0EWS.LIZ(Boolean.FALSE);
            case 132194817:
                if (!str.equals("hasVideo")) {
                    return null;
                }
                return C0EWS.LIZ(Boolean.FALSE);
            case 132726225:
                if (!str.equals("sampleImage")) {
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" for Layer is not yet supported");
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalStateException(strRelease2);
            case 747804969:
                if (!str.equals("position")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EW1
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        final C0EUM withContext = (C0EUM) obj;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj4, "<unused var>");
                        return new C0EW0(new C0EWV() { // from class: X.0EVe
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
                                C0EUM c0eum = withContext;
                                Intrinsics.checkNotNullParameter(c0et8, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ex9, "<unused var>");
                                Intrinsics.checkNotNullParameter(c0ev2, "<unused var>");
                                return c0eum.LJIIZILJ().LJI;
                            }
                        });
                    }
                });
            case 951530617:
                if (!str.equals(MiPushMessage.KEY_CONTENT)) {
                    return null;
                }
                C370400EXj.LIZ(1, str, list);
                return new C0EVK(this, C0EXC.LIZ(0, list));
            case 1052666732:
                if (!str.equals("transform")) {
                    return null;
                }
                return new OpTransformContext(this) { // from class: X.0EVf
                    public final C0EWV LIZ;

                    {
                        Intrinsics.checkNotNullParameter(this, "layer");
                        this.LIZ = this;
                    }

                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Object objLIZ = this.LIZ.LIZ(property, context, state);
                        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.layers.Layer");
                        return ((C0EUM) objLIZ).LJIIZILJ();
                    }
                };
            case 1925105515:
                if (!str.equals("inPoint")) {
                    return null;
                }
                return C0EW9.LIZ(this, new Function4() { // from class: X.0EVs
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        C0EUM withContext = (C0EUM) obj;
                        C0EV2 s = (C0EV2) obj4;
                        Intrinsics.checkNotNullParameter(withContext, "$this$withContext");
                        Intrinsics.checkNotNullParameter(obj2, "<unused var>");
                        Intrinsics.checkNotNullParameter(obj3, "<unused var>");
                        Intrinsics.checkNotNullParameter(s, "s");
                        Float fLJIL = withContext.LJIL();
                        if (fLJIL != null) {
                            return Float.valueOf(fLJIL.floatValue() / s.LIZ.LIZ.LIZ);
                        }
                        return C370390EXi.LIZ;
                    }
                });
            default:
                return null;
        }
    }
}
