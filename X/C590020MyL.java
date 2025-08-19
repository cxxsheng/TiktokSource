package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0MyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590020MyL {
    public final ECHybridRecyclerView LIZ;
    public VirtualLayoutManager LIZIZ;
    public RecyclerView.RecycledViewPool LIZJ;
    public Field LIZLLL;
    public Field LJ;
    public boolean LJFF;
    public boolean LJI;

    public C590020MyL(ECHybridRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO] */
    public final void LIZ(final int i, int i2, long j) {
        int i3;
        Integer itemType;
        ECHybridListVO eCHybridListVO;
        ArrayList<ECHybridListSectionVO> sections;
        T t2 = 0;
        if (this.LIZIZ == null) {
            VirtualLayoutManager layoutManager = this.LIZ.getLayoutManager();
            if (!(layoutManager instanceof VirtualLayoutManager)) {
                layoutManager = null;
            }
            this.LIZIZ = layoutManager;
            try {
                Field declaredField = RecyclerView.class.getDeclaredField("mRecycler");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this.LIZ);
                if (obj instanceof RecyclerView.Recycler) {
                }
                if (this.LIZJ == null) {
                    this.LIZJ = this.LIZ.getRecycledViewPool();
                }
                this.LJFF = true;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.pre28.ech7", "incad", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (this.LJFF && this.LIZIZ != null) {
            DataResolver dataResolver = this.LIZ.getAdapter().d;
            int i4 = -1;
            if (dataResolver != null && (eCHybridListVO = dataResolver.i) != null && (sections = eCHybridListVO.getSections()) != null) {
                Iterator<ECHybridListSectionVO> it = sections.iterator();
                i3 = 0;
                int i5 = -1;
                while (it.hasNext()) {
                    ArrayList<ECHybridListItemVO> items = it.next().getItems();
                    if (items != null) {
                        Iterator<ECHybridListItemVO> it2 = items.iterator();
                        while (it2.hasNext()) {
                            i5++;
                            Integer itemType2 = it2.next().getItemType();
                            if (itemType2 != null && itemType2.intValue() == i && (i3 = i3 + 1) == 1) {
                                i4 = i5;
                            }
                        }
                    }
                }
            } else {
                i3 = 0;
            }
            Pair pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i4));
            if (((Number) pair.getFirst()).intValue() >= i2 || ((Number) pair.getSecond()).intValue() < 0) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            DataResolver dataResolver2 = this.LIZ.getAdapter().d;
            if (dataResolver2 != null) {
                objectRef.element = dataResolver2.LJFF(((Number) pair.getSecond()).intValue());
                HashMap<String, ECHybridListVO.ECHybridListItemConfig> map = dataResolver2.d;
                if (map != null) {
                    t2 = map.get(String.valueOf(i));
                }
                objectRef2.element = t2;
            }
            ECHybridListItemVO eCHybridListItemVO = (ECHybridListItemVO) objectRef.element;
            if (eCHybridListItemVO == null || (itemType = eCHybridListItemVO.getItemType()) == null || itemType.intValue() != i || objectRef2.element == 0) {
                return;
            }
            int iMin = Math.min(i2 - ((Number) pair.getFirst()).intValue(), 8);
            for (int i6 = 0; i6 < iMin && !this.LJI; i6++) {
                TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0MyM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView.LayoutParams layoutParams;
                        Unit unit;
                        C590020MyL c590020MyL = this.a;
                        ECHybridListItemVO eCHybridListItemVO2 = objectRef.element;
                        int i7 = i;
                        ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig = objectRef2.element;
                        c590020MyL.getClass();
                        if (eCHybridListItemVO2 != null && eCHybridListItemConfig != null) {
                            try {
                                if (!c590020MyL.LJI) {
                                    BaseViewHolder baseViewHolderOnCreateViewHolder = c590020MyL.LIZ.getAdapter().onCreateViewHolder(i7, c590020MyL.LIZ);
                                    if (baseViewHolderOnCreateViewHolder.itemView.getLayoutParams() != null) {
                                        if (baseViewHolderOnCreateViewHolder.itemView.getLayoutParams() instanceof RecyclerView.LayoutParams) {
                                            ViewGroup.LayoutParams layoutParams2 = baseViewHolderOnCreateViewHolder.itemView.getLayoutParams();
                                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                                            layoutParams = (RecyclerView.LayoutParams) layoutParams2;
                                        } else {
                                            layoutParams = new RecyclerView.LayoutParams(baseViewHolderOnCreateViewHolder.itemView.getLayoutParams());
                                        }
                                        if (c590020MyL.LIZLLL == null) {
                                            Field declaredField2 = RecyclerView.ViewHolder.class.getDeclaredField("mItemViewType");
                                            c590020MyL.LIZLLL = declaredField2;
                                            if (declaredField2 != null) {
                                                declaredField2.setAccessible(true);
                                            }
                                        }
                                        Field field = c590020MyL.LIZLLL;
                                        if (field != null) {
                                            field.set(baseViewHolderOnCreateViewHolder, Integer.valueOf(i7));
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(baseViewHolderOnCreateViewHolder.itemView, layoutParams);
                                        if (c590020MyL.LJ == null) {
                                            Field declaredField3 = RecyclerView.LayoutParams.class.getDeclaredField("mViewHolder");
                                            c590020MyL.LJ = declaredField3;
                                            if (declaredField3 != null) {
                                                declaredField3.setAccessible(true);
                                            }
                                        }
                                        Field field2 = c590020MyL.LJ;
                                        if (field2 != null) {
                                            field2.set(layoutParams, baseViewHolderOnCreateViewHolder);
                                        }
                                        baseViewHolderOnCreateViewHolder.setItemData(eCHybridListItemVO2);
                                        baseViewHolderOnCreateViewHolder.onBind(eCHybridListItemVO2.getItemData(), String.valueOf(i7), eCHybridListItemConfig);
                                        RecyclerView.RecycledViewPool recycledViewPool = c590020MyL.LIZJ;
                                        if (recycledViewPool != null) {
                                            recycledViewPool.putRecycledView(baseViewHolderOnCreateViewHolder);
                                            unit = Unit.INSTANCE;
                                        } else {
                                            unit = null;
                                        }
                                        Result.m1866constructorimpl(unit);
                                    }
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.e.hy.lis.pre28.ech7", "cholandsa", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                }, i6 * j);
            }
        }
    }
}
