package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatGroupTipBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.RelationType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1832310xfm<T, LP extends ViewGroup.MarginLayoutParams> extends AbstractC1832320xfn<T> {
    public final List<Block<?>> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final Map<Block<?>, LP> f3796t = new LinkedHashMap();

    public abstract LP LJJIJL();

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public RelationType LJJIJLIJ() {
        return RelationType.CONSTRAINT_CHILD;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final ViewGroup.MarginLayoutParams LJIILIIL() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public void onDestroy() {
        LJJIL();
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        Iterator<Block<?>> it = this.s.iterator();
        while (it.hasNext()) {
            getLifecycleCompat().addObserver(it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final boolean LJJ() {
        Iterator<Block<?>> it = this.s.iterator();
        while (it.hasNext()) {
            if (it.next().LJJ()) {
                return true;
            }
        }
        return false;
    }

    public final View LJJIJIIJIL() {
        Context context;
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null && (context = c394640FSp.LIZ) != null) {
            return LJIJI(context, LJIILIIL());
        }
        return null;
    }

    public final void LJJIZ() {
        List<Block<?>> list = this.s;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<Block<?>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().g == 0) {
                    LJJIIJ(0);
                    return;
                }
            }
        }
        LJJIIJ(8);
    }

    public final void LJJIL() {
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            Block block = (Block) it.next();
            int i = C792110UvW.LIZ[this.r.getCurrentState().ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            block.onPause();
                            block.onStop();
                            block.onDestroy();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        block.onStop();
                        block.onDestroy();
                    }
                } else {
                    block.onDestroy();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current block = ");
                sb.append(getClass().getSimpleName());
                sb.append(" error, current statue = ");
                sb.append(this.r.getCurrentState());
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
            this.r.removeObserver(block);
            View viewLJIILJJIL = LJIILJJIL();
            Intrinsics.checkNotNull(viewLJIILJJIL, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) viewLJIILJJIL, block.LJIILJJIL());
        }
        ((ArrayList) this.s).clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJJIII(C394640FSp blockContext) {
        Intrinsics.checkNotNullParameter(blockContext, "blockContext");
        this.d = blockContext;
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            Block<?> block = (Block) it.next();
            LJJIJIL(blockContext, block);
            this.r.addObserver(block);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T LJJIIZ(Block<?> block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!z) {
            return this;
        }
        LJJIIJZLJL(block, LJJIJL(), true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIJI(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        super.LJIJI(context, layoutConfig);
        View viewLJIILJJIL = LJIILJJIL();
        Intrinsics.checkNotNull(viewLJIILJJIL, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewLJIILJJIL;
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            Block block = (Block) it.next();
            LP lpRemove = this.f3796t.remove(block);
            if (lpRemove == null && (lpRemove = block.LJIILIIL()) == null) {
                lpRemove = LJJIJL();
            }
            block.LJIJI(context, lpRemove);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(block.LJIILJJIL(), lpRemove);
            viewGroup.addView(block.LJIILJJIL());
        }
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIL(C394640FSp c394640FSp, Block<?> block) {
        InterfaceC390600FDb interfaceC390600FDb;
        Pair<Class<?>, Object> pairLJIIIZ;
        C1832220xfd c1832220xfdLJIILLIIL = LJIILLIIL();
        block.getClass();
        Intrinsics.checkNotNullParameter(c1832220xfdLJIILLIIL, "<set-?>");
        block.b = c1832220xfdLJIILLIIL;
        block.LJJIII(c394640FSp);
        if ((block instanceof InterfaceC390600FDb) && (interfaceC390600FDb = (InterfaceC390600FDb) block) != null && (pairLJIIIZ = interfaceC390600FDb.LJIIIZ()) != null) {
            Class<?> clazz = pairLJIIIZ.getFirst();
            int i = block.f;
            Object instance = pairLJIIIZ.getSecond();
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(instance, "instance");
            Map<Integer, Object> linkedHashMap = (Map) ((LinkedHashMap) c394640FSp.LJ).get(clazz);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(Integer.valueOf(i), instance);
            c394640FSp.LJ.put(clazz, linkedHashMap);
        }
    }

    public static void LJJIJ(AbstractC1832310xfm abstractC1832310xfm, Block existedBlock, GroupChatGroupTipBlock newBlock) {
        Intrinsics.checkNotNullParameter(existedBlock, "existedBlock");
        Intrinsics.checkNotNullParameter(newBlock, "newBlock");
        LJJIJIIJI(abstractC1832310xfm, existedBlock, newBlock, abstractC1832310xfm.LJJIJL());
    }

    public final AbstractC1832310xfm LJJIIJZLJL(Block block, ViewGroup.MarginLayoutParams layoutConfig, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        if (!z) {
            return this;
        }
        LJJIIZI(this, block, ((ArrayList) this.s).size(), layoutConfig);
        return this;
    }

    public static void LJJIJIIJI(AbstractC1832310xfm abstractC1832310xfm, Block existedBlock, GroupChatGroupTipBlock newBlock, ViewGroup.MarginLayoutParams layoutConfig) {
        abstractC1832310xfm.getClass();
        Intrinsics.checkNotNullParameter(existedBlock, "existedBlock");
        Intrinsics.checkNotNullParameter(newBlock, "newBlock");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        int iIndexOf = ((ArrayList) abstractC1832310xfm.s).indexOf(existedBlock);
        if (iIndexOf >= 0) {
            LJJIIZI(abstractC1832310xfm, newBlock, iIndexOf, layoutConfig);
        }
    }

    public static void LJJIIZI(AbstractC1832310xfm abstractC1832310xfm, Block block, int i, ViewGroup.MarginLayoutParams layoutConfig) {
        AbstractC1832310xfm abstractC1832310xfm2;
        abstractC1832310xfm.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        C394640FSp c394640FSp = abstractC1832310xfm.d;
        if (c394640FSp != null) {
            abstractC1832310xfm.LJJIJIL(c394640FSp, block);
        }
        if (abstractC1832310xfm.e != null) {
            View viewLJIILJJIL = abstractC1832310xfm.LJIILJJIL();
            Intrinsics.checkNotNull(viewLJIILJJIL, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewLJIILJJIL;
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            block.LJIJI(context, layoutConfig);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(block.LJIILJJIL(), layoutConfig);
            if (i >= 0 && i <= ((ArrayList) abstractC1832310xfm.s).size()) {
                viewGroup.addView(block.LJIILJJIL(), i);
            } else {
                viewGroup.addView(block.LJIILJJIL());
            }
            if (abstractC1832310xfm.p) {
                abstractC1832310xfm.r.addObserver(block);
            }
        } else {
            abstractC1832310xfm.f3796t.put(block, layoutConfig);
        }
        if (i >= 0 && i <= ((ArrayList) abstractC1832310xfm.s).size()) {
            ((ArrayList) abstractC1832310xfm.s).add(i, block);
        } else {
            ((ArrayList) abstractC1832310xfm.s).add(block);
        }
        block.h = abstractC1832310xfm;
        RelationType relationTypeLJJIJLIJ = null;
        if ((block instanceof AbstractC1832310xfm) && (abstractC1832310xfm2 = (AbstractC1832310xfm) block) != null) {
            relationTypeLJJIJLIJ = abstractC1832310xfm2.LJJIJLIJ();
        }
        RelationType relationType = RelationType.CONSTRAINT_CHILD;
        if (relationTypeLJJIJLIJ == relationType) {
            ((AbstractC1832310xfm) block).LJJIZ();
        }
        if (abstractC1832310xfm.LJJIJLIJ() == relationType) {
            abstractC1832310xfm.LJJIZ();
        }
    }
}
