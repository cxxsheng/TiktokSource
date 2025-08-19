package X;

import Y.AFunctionS232S0000000_19;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1ENv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2284641ENv<T> extends C2284441ENb<T> implements InterfaceC2284671ENy<T>, InterfaceC19895912mA<T> {
    public final AbstractC2284641ENv<T>.a<T> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<AbstractC952980anV<T>> f4799t = new ArrayList();
    public final C2284661ENx u = new C1636780saP<String, V>() { // from class: X.1ENx
        {
            new AFunctionS232S0000000_19(8);
            new Function4() { // from class: X.1ENz
                @Override // io.reactivex.functions.Function4
                public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                    return obj4;
                }
            };
            new BiFunction() { // from class: X.1EO0
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return obj2;
                }
            };
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ENx] */
    public AbstractC2284641ENv() {
        AbstractC2284641ENv<T>.a<T> aVar = new a<>(this);
        this.s = aVar;
        aVar.LLLLLZ(this);
    }

    /* renamed from: X.1ENv$a */
    public class a<T> extends C2284631ENu<T> {
        public a(final InterfaceC2284671ENy interfaceC2284671ENy) {
            new C1ENT<T>(interfaceC2284671ENy) { // from class: X.1ENu
                public final InterfaceC2284671ENy r;

                @Override // X.C1ENT
                public final int LLLLLL() {
                    this.r.getClass();
                    return R.layout.__res_0x7f0d38ef;
                }

                {
                    super(new DiffUtil.ItemCallback<T>(interfaceC2284671ENy) { // from class: X.1ENw
                        public final InterfaceC2284671ENy<T> LIZ;

                        {
                            this.LIZ = interfaceC2284671ENy;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                        public final boolean areContentsTheSame(T t2, T t3) {
                            this.LIZ.getClass();
                            return t2.equals(t3);
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                        public final boolean areItemsTheSame(T t2, T t3) {
                            this.LIZ.getClass();
                            if (t2 == t3) {
                                return true;
                            }
                            return false;
                        }
                    });
                    this.r = interfaceC2284671ENy;
                }

                @Override // X.C1ENT
                public final int LLLLLLJ(Object obj) {
                    AbstractC2284641ENv abstractC2284641ENv = (AbstractC2284641ENv) this.r;
                    return ((ArrayList) abstractC2284641ENv.f4799t).indexOf(abstractC2284641ENv.al1(obj));
                }

                @Override // X.C1ENT
                public final void LLLLLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
                    InterfaceC2284671ENy interfaceC2284671ENy2 = this.r;
                    getItem(i);
                    interfaceC2284671ENy2.getClass();
                }

                @Override // X.C1ENT
                public final RecyclerView.ViewHolder LLLLLLLZIL(int i, ViewGroup viewGroup) {
                    final AbstractC2284641ENv abstractC2284641ENv = (AbstractC2284641ENv) this.r;
                    abstractC2284641ENv.getClass();
                    try {
                        final C952940anR c952940anRLIZ = ((AbstractC952980anV) ((ArrayList) abstractC2284641ENv.f4799t).get(i)).LIZ(viewGroup);
                        c952940anRLIZ.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1ENt
                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewDetachedFromWindow(View view) {
                                RecyclerView.ViewHolder viewHolder = c952940anRLIZ;
                                if (viewHolder instanceof C0BF6) {
                                    ((C0BF6) viewHolder).unbind();
                                }
                                RecyclerView.ViewHolder viewHolder2 = c952940anRLIZ;
                                if (viewHolder2 instanceof C952940anR) {
                                    Object obj = ((HashMap) ((C952940anR) viewHolder2).d).get("__________");
                                    AbstractC952980anV abstractC952980anVAl1 = abstractC2284641ENv.al1(obj);
                                    if (abstractC952980anVAl1 instanceof AbstractC952970anU) {
                                        ((AbstractC952970anU) abstractC952980anVAl1).LJ((C952940anR) c952940anRLIZ, obj);
                                    }
                                }
                            }

                            @Override // android.view.View.OnAttachStateChangeListener
                            public final void onViewAttachedToWindow(View view) {
                                int adapterPosition;
                                RecyclerView.ViewHolder viewHolder = c952940anRLIZ;
                                if (!(viewHolder instanceof C0BF6) || (adapterPosition = viewHolder.getAdapterPosition()) < 0) {
                                    return;
                                }
                                Object item = abstractC2284641ENv.s.getItem(adapterPosition);
                                AbstractC952980anV abstractC952980anVAl1 = abstractC2284641ENv.al1(item);
                                if (abstractC952980anVAl1 instanceof AbstractC952970anU) {
                                    RecyclerView.ViewHolder viewHolder2 = c952940anRLIZ;
                                    if (viewHolder2 instanceof C952940anR) {
                                        ((HashMap) ((C952940anR) viewHolder2).d).put("__________", item);
                                        ((AbstractC952970anU) abstractC952980anVAl1).LIZJ((C952940anR) c952940anRLIZ, item);
                                    }
                                }
                                if (item instanceof C2284611ENs) {
                                    item.getClass();
                                    C0BF6 c0bf6 = (C0BF6) c952940anRLIZ;
                                    c0bf6.getClass();
                                    c0bf6.bind(null, adapterPosition);
                                } else {
                                    ((C0BF6) c952940anRLIZ).bind(item, adapterPosition);
                                }
                                if (((C0BF6) c952940anRLIZ).h2()) {
                                    abstractC2284641ENv.s.LLLLLLZ(c952940anRLIZ);
                                }
                            }
                        });
                        return c952940anRLIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.sim62.sim63", "ocvhol", "java/lang/Exception", ProfileManager.VERSION);
                        return new C05BX(viewGroup);
                    }
                }
            };
        }

        @Override // X.C1ENT
        public final void LLLLLLZ(RecyclerView.ViewHolder viewHolder) {
            super.LLLLLLZ(viewHolder);
        }

        @Override // X.C1ENT, X.C1AJ2
        public final T getItem(int i) {
            return (T) super.getItem(i);
        }

        @Override // X.C1ENT, androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof C0BF6) {
                return;
            }
            super.onViewRecycled(viewHolder);
        }
    }

    public final AbstractC952980anV<T> al1(T t2) {
        Iterator it = ((ArrayList) this.f4799t).iterator();
        while (it.hasNext()) {
            AbstractC952980anV<T> abstractC952980anV = (AbstractC952980anV) it.next();
            if (abstractC952980anV.LIZIZ(t2)) {
                return abstractC952980anV;
            }
        }
        return null;
    }
}
