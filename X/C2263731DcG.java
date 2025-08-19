package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixAdapter;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixViewHolder;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.social.experiment.SupportRecentDelete;
import com.ss.android.ugc.aweme.social.utils.PrivateTabManager;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263731DcG implements GenericViewHolderFactoryManagerOwner<MediaMixListViewHolder, ViewHolderFactoryManager<MediaMixListViewHolder>> {
    public final LifecycleOwner a;
    public final JediViewHolderFactoryManager<MediaMixListViewHolder> b;

    @Override // com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner
    public final ViewHolderFactoryManager getManager() {
        return this.b;
    }

    public C2263731DcG(FragmentActivity owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
        JediViewHolderFactoryManager<MediaMixListViewHolder> jediViewHolderFactoryManager = new JediViewHolderFactoryManager<>(owner);
        this.b = jediViewHolderFactoryManager;
        ViewHolderFactoryRegistry.DefaultImpls.register$default(jediViewHolderFactoryManager, (Function1) null, (Function2) null, AFLambdaS407S0000000_48.get$arr$(134), 3, (Object) null);
    }

    public final MediaMixListViewHolder LIZIZ(ViewGroup parent, MediaPlayletList mediaPlayletList) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JediViewHolderFactoryManager<MediaMixListViewHolder> jediViewHolderFactoryManager = this.b;
        MediaMixListViewHolder mediaMixListViewHolderCreateViewHolder = jediViewHolderFactoryManager.createViewHolder(parent, jediViewHolderFactoryManager.findItemViewType(0));
        mediaMixListViewHolderCreateViewHolder.f11847t = null;
        mediaMixListViewHolderCreateViewHolder.f = mediaPlayletList;
        mediaMixListViewHolderCreateViewHolder.u = null;
        return mediaMixListViewHolderCreateViewHolder;
    }

    public final void LIZ(final MediaMixListViewHolder holder, int i, MediaMixList mediaMixList, MediaPlayletList mediaPlayletList, MediaPlayletList mediaPlayletList2, CombineMixListResponse combineMixListResponse, String str, int i2, String str2, String str3, String str4, FragmentActivity owner) {
        int size;
        String str5;
        Integer numValueOf;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        String str6 = str4;
        String str7 = str3;
        String str8 = str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(owner, "owner");
        holder.q = str;
        if (str8 == null) {
            str8 = "";
        }
        holder.o = str8;
        if (str7 == null) {
            str7 = "";
        }
        holder.p = str7;
        if (str6 == null) {
            str6 = "";
        }
        holder.r = str6;
        holder.v = owner;
        holder.s = Integer.valueOf(i2);
        ViewGroup viewGroup3 = null;
        this.b.bindViewHolder(holder, Unit.INSTANCE, i, null);
        if (Intrinsics.areEqual(holder.f11847t, mediaMixList) && Intrinsics.areEqual(mediaPlayletList, holder.f) && Intrinsics.areEqual(holder.u, mediaPlayletList2) && Intrinsics.areEqual(holder.e, combineMixListResponse)) {
            return;
        }
        if (SupportRecentDelete.LIZ()) {
            holder.i2().setState(new ALambdaS932S0100000_48(combineMixListResponse, 372));
        }
        holder.f11847t = mediaMixList;
        holder.f = mediaPlayletList;
        holder.u = mediaPlayletList2;
        holder.e = combineMixListResponse;
        View view = holder.f11846m;
        if (view != null) {
            view.setVisibility(8);
        }
        holder.h.setVisibility(8);
        List<Object> listH2 = holder.h2();
        if (holder.o2()) {
            size = ((ArrayList) listH2).size() + 1;
        } else {
            size = ((ArrayList) listH2).size();
        }
        if (!holder.o2() && PrivateTabManager.LIZJ() && size == 1 && 1 != 0) {
            holder.h.setVisibility(8);
            holder.h.setAdapter(null);
            View view2 = holder.f11846m;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View viewInflate = holder.f11846m;
            if (viewInflate == null) {
                viewInflate = holder.j.inflate();
            }
            holder.f11846m = viewInflate;
            if (viewInflate != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.upo);
            } else {
                viewGroup = null;
            }
            View view3 = holder.f11846m;
            if (view3 != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yfc);
            } else {
                viewGroup2 = null;
            }
            View view4 = holder.f11846m;
            if (view4 != null) {
                viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.yfd);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            if (size != 1) {
                if (size == 2) {
                    Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) listH2);
                    Object obj = ((ArrayList) listH2).get(1);
                    if (objFirst instanceof CombineMixListResponse) {
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                            LayoutParamExtensionsKt.LJ(viewGroup, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        holder.l2(viewGroup, objFirst);
                    } else {
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        holder.l2(viewGroup2, objFirst);
                    }
                    if (viewGroup2 != null) {
                        if (viewGroup2.getVisibility() == 0) {
                            if (viewGroup3 != null) {
                                viewGroup3.setVisibility(0);
                            }
                            holder.l2(viewGroup3, obj);
                        } else {
                            viewGroup2.setVisibility(0);
                            holder.l2(viewGroup2, obj);
                        }
                    } else {
                        holder.l2(viewGroup2, obj);
                    }
                }
            } else {
                Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) listH2);
                if (objFirst2 instanceof CombineMixListResponse) {
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                        LayoutParamExtensionsKt.LJ(viewGroup, 0);
                    }
                    holder.l2(viewGroup, objFirst2);
                } else {
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    holder.l2(viewGroup2, objFirst2);
                }
            }
            holder.l.setVisibility(8);
        } else {
            ArrayList arrayList = (ArrayList) listH2;
            if (arrayList.size() == 1 && !holder.o2()) {
                holder.h.setVisibility(8);
                holder.h.setAdapter(null);
                View view5 = holder.f11846m;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                if (holder.f11846m == null) {
                    holder.f11846m = holder.i.inflate();
                    if (C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported() && !JxPostTabLayoutStyleExp.LIZ()) {
                        View view6 = holder.f11846m;
                        if (view6 != null) {
                            LayoutParamExtensionsKt.setLayoutMarginLeft(view6, PandaViewUtils.LJIIL(8.0f));
                        }
                        View view7 = holder.f11846m;
                        if (view7 != null) {
                            LayoutParamExtensionsKt.LJFF(view7, PandaViewUtils.LJIIL(8.0f));
                        }
                    }
                }
                Object objFirst3 = CollectionsKt___CollectionsKt.first((List<? extends Object>) listH2);
                if (objFirst3 instanceof MixStruct) {
                    holder.k2((MixStruct) objFirst3, holder.f11846m);
                } else if (objFirst3 instanceof SeriesStructV2) {
                    holder.m2(holder.f11846m, (SeriesStructV2) objFirst3);
                }
                holder.l.setVisibility(8);
            } else {
                LifecycleOwner lifecycleOwner = holder.v;
                Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((C2037907rq) ViewModelProviders.of((FragmentActivity) lifecycleOwner).get(C2037907rq.class)).a.setValue(Boolean.valueOf(holder.o2()));
                View view8 = holder.f11846m;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                holder.h.setVisibility(0);
                MediaMixAdapter mediaMixAdapter = holder.g;
                if (mediaMixAdapter != null) {
                    holder.h.setAdapter(mediaMixAdapter);
                    MediaMixAdapter mediaMixAdapter2 = holder.g;
                    if (mediaMixAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        mediaMixAdapter2 = null;
                    }
                    mediaMixAdapter2.getClass();
                } else {
                    holder.g = new MediaMixAdapter(holder.getHost(), holder.i2(), Intrinsics.areEqual(holder.o, AccountProxyService.userService().getCurUserId()), holder.r, holder.s);
                    holder.h.setLayoutManager(new WrapLinearLayoutManager(holder.itemView.getContext(), 0));
                    RecyclerView recyclerView = holder.h;
                    MediaMixAdapter mediaMixAdapter3 = holder.g;
                    if (mediaMixAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        mediaMixAdapter3 = null;
                    }
                    recyclerView.setAdapter(mediaMixAdapter3);
                    holder.h.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0kBr
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view9, RecyclerView parent, RecyclerView.State state) {
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view9, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            MediaMixListViewHolder mediaMixListViewHolder = holder;
                            mediaMixListViewHolder.getClass();
                            int childAdapterPosition = parent.getChildAdapterPosition(view9);
                            if (childAdapterPosition == 0) {
                                outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                outRect.right = MathKt__MathJVMKt.roundToInt(mediaMixListViewHolder.c);
                                return;
                            }
                            MediaMixAdapter mediaMixAdapter4 = mediaMixListViewHolder.g;
                            if (mediaMixAdapter4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                mediaMixAdapter4 = null;
                            }
                            if (childAdapterPosition == mediaMixAdapter4.getItemCount() - 1) {
                                outRect.left = MathKt__MathJVMKt.roundToInt(mediaMixListViewHolder.b);
                                outRect.right = mediaMixListViewHolder.d;
                            } else {
                                outRect.left = MathKt__MathJVMKt.roundToInt(mediaMixListViewHolder.b);
                                outRect.right = MathKt__MathJVMKt.roundToInt(mediaMixListViewHolder.c);
                            }
                        }
                    });
                    holder.h.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder$manyMixesInit$2
                        public int a;
                        public int b;

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrollStateChanged(RecyclerView recyclerView2, int i3) {
                            String str9;
                            Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                            super.onScrollStateChanged(recyclerView2, i3);
                            if (this.a == 1) {
                                if (this.b < recyclerView2.computeHorizontalScrollOffset()) {
                                    str9 = "left";
                                } else {
                                    str9 = "right";
                                }
                                MediaMixListViewHolder mediaMixListViewHolder = holder;
                                mediaMixListViewHolder.withState(mediaMixListViewHolder.i2(), new ALambdaS64S1000000_13(str9, 15));
                            }
                            this.a = i3;
                            this.b = recyclerView2.computeHorizontalScrollOffset();
                        }
                    });
                    MediaMixAdapter mediaMixAdapter4 = holder.g;
                    if (mediaMixAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        mediaMixAdapter4 = null;
                    }
                    mediaMixAdapter4.o = new InterfaceC1512505pI() { // from class: X.1DcK
                        @Override // X.InterfaceC1512505pI
                        public final void loadMore() {
                        }
                    };
                }
                ArrayList arrayList2 = new ArrayList();
                if (!arrayList.isEmpty()) {
                    int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                    Iterator it = arrayList.iterator();
                    float fDip2Px = 0.0f;
                    int i3 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (fDip2Px <= screenWidth * 1.5f) {
                            if (next instanceof MixStruct) {
                                str5 = ((MixStruct) next).mixName;
                            } else if (!(next instanceof SeriesStructV2) || (str5 = ((SeriesStructV2) next).seriesName) == null) {
                                str5 = "";
                            }
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            int i5 = MediaMixViewHolder.h;
                            if (str5 != null) {
                                numValueOf = Integer.valueOf(str5.length());
                            } else {
                                numValueOf = null;
                            }
                            fDip2Px += UIUtils.dip2Px(applicationContext, ((C0G0D.LJI(numValueOf) + 2) * 13.0f) + 26);
                            arrayList2.add(next);
                        }
                        i3 = i4;
                    }
                }
                MediaMixAdapter mediaMixAdapter5 = holder.g;
                if (mediaMixAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    mediaMixAdapter5 = null;
                }
                mediaMixAdapter5.getClass();
                DiffableAdapter.DefaultImpls.submitList(mediaMixAdapter5, arrayList2);
                holder.h.scrollToPosition(0);
                holder.l.setVisibility(0);
            }
        }
        holder.i2().setState(new ALambdaS932S0100000_48(listH2, (List<String>) 373));
    }
}
