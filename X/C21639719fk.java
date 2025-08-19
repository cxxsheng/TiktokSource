package X;

import android.animation.Animator;
import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorDoubleLineAnimationIdlUpdate;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.AnchorModuleAnimation;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.ModuleTypeEnum;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.StrategyTypeEnum;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.SubDescModuleAnimation;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21639719fk {
    public Map<ModuleTypeEnum, AbstractC21640019fn> LIZ;
    public String LIZIZ;
    public C21640919fw LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final boolean LIZIZ(ModuleTypeEnum moduleType) {
        AbstractC21640019fn abstractC21640019fn;
        C21641119fy c21641119fy;
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Map<ModuleTypeEnum, AbstractC21640019fn> map = this.LIZ;
        if (map == null || (abstractC21640019fn = map.get(moduleType)) == null || (c21641119fy = abstractC21640019fn.LIZ) == null || !c21641119fy.LIZIZ) {
            return false;
        }
        return true;
    }

    public final AbstractC21640019fn LIZJ(ModuleTypeEnum moduleTypeEnum) {
        AbstractC21640019fn abstractC21640019fn;
        Map<ModuleTypeEnum, AbstractC21640019fn> map = this.LIZ;
        if (map == null || (abstractC21640019fn = (AbstractC21640019fn) ((LinkedHashMap) map).get(moduleTypeEnum)) == null) {
            int i = C21641019fx.LIZ[moduleTypeEnum.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return new C21640419fr();
                    }
                    return null;
                }
                if (FeedAnchorDoubleLineAnimationIdlUpdate.LIZ()) {
                    return new SubDescModuleAnimation();
                }
                return null;
            }
            return new AnchorModuleAnimation();
        }
        return abstractC21640019fn;
    }

    public final void LIZ(ModuleTypeEnum moduleTypeEnum, AbstractC21639519fi listener) {
        Map<ModuleTypeEnum, AbstractC21640019fn> map;
        AbstractC21640019fn abstractC21640019fn;
        Intrinsics.checkNotNullParameter(moduleTypeEnum, "moduleTypeEnum");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZLLL && (map = this.LIZ) != null && (abstractC21640019fn = (AbstractC21640019fn) ((LinkedHashMap) map).get(moduleTypeEnum)) != null) {
            if (abstractC21640019fn.LIZLLL == null) {
                abstractC21640019fn.LIZLLL = new ArrayList();
            }
            List<Animator.AnimatorListener> list = abstractC21640019fn.LIZLLL;
            if (list != null) {
                ((ArrayList) list).add(listener);
            }
        }
    }

    public final void LIZLLL(String str, StrategyTypeEnum strategyType, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        View view;
        View view2;
        TextView textView;
        View view3;
        View view4;
        View view5;
        TextView textView2;
        View view6;
        View view7;
        View view8;
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        boolean z = true;
        if (str != null && Intrinsics.areEqual(this.LIZIZ, str) && commonAnchorBasicInfoStruct != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("manager startAnimation ");
            sb.append(str);
            sb.append(',');
            sb.append(strategyType);
            C21641219fz.LIZIZ("AnchorFrameworkAnimationManager", StringBuilderCache.release(sb));
            Map<ModuleTypeEnum, AbstractC21640019fn> map = this.LIZ;
            if (map != null) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                AbstractC21640019fn abstractC21640019fn = (AbstractC21640019fn) linkedHashMap.get(ModuleTypeEnum.Anchor);
                TextView textView3 = null;
                if (abstractC21640019fn != null) {
                    C21640919fw c21640919fw = this.LIZJ;
                    if (c21640919fw != null) {
                        view6 = c21640919fw.LIZ;
                        view7 = c21640919fw.LIZIZ;
                    } else {
                        view6 = null;
                        view7 = null;
                    }
                    View[] viewArr = new View[1];
                    if (c21640919fw != null) {
                        view8 = c21640919fw.LJFF;
                    } else {
                        view8 = null;
                    }
                    viewArr[0] = view8;
                    abstractC21640019fn.LJFF(strategyType, view6, view7, viewArr);
                }
                AbstractC21640019fn abstractC21640019fn2 = (AbstractC21640019fn) linkedHashMap.get(ModuleTypeEnum.SubDesc);
                if (abstractC21640019fn2 != null) {
                    C21640919fw c21640919fw2 = this.LIZJ;
                    if (c21640919fw2 != null) {
                        view3 = c21640919fw2.LIZ;
                        view4 = c21640919fw2.LJFF;
                    } else {
                        view3 = null;
                        view4 = null;
                    }
                    View[] viewArr2 = new View[2];
                    if (c21640919fw2 != null) {
                        view5 = c21640919fw2.LJI;
                    } else {
                        view5 = null;
                    }
                    viewArr2[0] = view5;
                    if (c21640919fw2 != null) {
                        textView2 = c21640919fw2.LJII;
                    } else {
                        textView2 = null;
                    }
                    viewArr2[1] = textView2;
                    abstractC21640019fn2.LJFF(strategyType, view3, view4, viewArr2);
                }
                AbstractC21640019fn abstractC21640019fn3 = (AbstractC21640019fn) linkedHashMap.get(ModuleTypeEnum.Suffix);
                if (abstractC21640019fn3 != null) {
                    C21640919fw c21640919fw3 = this.LIZJ;
                    if (c21640919fw3 != null) {
                        view = c21640919fw3.LIZIZ;
                        view2 = c21640919fw3.LIZJ;
                    } else {
                        view = null;
                        view2 = null;
                    }
                    View[] viewArr3 = new View[2];
                    if (c21640919fw3 != null) {
                        textView = c21640919fw3.LIZLLL;
                    } else {
                        textView = null;
                    }
                    viewArr3[0] = textView;
                    if (c21640919fw3 != null) {
                        textView3 = c21640919fw3.LJ;
                    }
                    viewArr3[1] = textView3;
                    abstractC21640019fn3.LJFF(strategyType, view, view2, viewArr3);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("error startAnimationOnStrategyType by:");
        sb2.append(this.LIZIZ);
        sb2.append(" != ");
        sb2.append(str);
        sb2.append(" , ");
        if (commonAnchorBasicInfoStruct != null) {
            z = false;
        }
        sb2.append(z);
        C21641219fz.LIZIZ("AnchorFrameworkAnimationManager", StringBuilderCache.release(sb2));
    }
}
