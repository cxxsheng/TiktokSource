package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824910xTq extends CategoryStickerAdapter {
    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final BaseStickerViewHolder<Effect> LLLLLJLJLL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0RWZ(parent, 11);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLIL(BaseStickerViewHolder<Effect> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLIL(holder);
        if (holder instanceof C0RWV) {
            ((C0RWV) holder).e = new C0RWY() { // from class: X.0xTt
                @Override // X.C0RWY
                public final boolean LIZ(Effect effect, Effect effect2) {
                    List<String> listEmptyList;
                    String strLIZJ;
                    String strLIZJ2;
                    String strLIZJ3;
                    if (C701110RVi.LJII(this.LIZ.g, effect2) && !C699860RQn.LJIIJJI(effect2)) {
                        String strLIZJ4 = null;
                        if ((effect == null || (strLIZJ3 = C425010Gem.LIZJ(effect)) == null || strLIZJ3.length() == 0) && effect2 != null && C425010Gem.LIZJ(effect2) != null) {
                            if (effect == null || (listEmptyList = effect.getTypes()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList(listEmptyList);
                            if (effect2 != null && (strLIZJ = C425010Gem.LIZJ(effect2)) != null) {
                                arrayList.add(strLIZJ);
                            }
                            if (effect != null) {
                                effect.setTypes(arrayList);
                            }
                            return true;
                        }
                        if (effect != null) {
                            strLIZJ2 = C425010Gem.LIZJ(effect);
                        } else {
                            strLIZJ2 = null;
                        }
                        if (effect2 != null) {
                            strLIZJ4 = C425010Gem.LIZJ(effect2);
                        }
                        return Intrinsics.areEqual(strLIZJ2, strLIZJ4);
                    }
                    return false;
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter
    public final void LLLLLLLZIL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        LLLLLLZ(R.string.__res_0x7f115b95, registry, new ALambdaS920S0100000_36(this, 569));
        LLLLLLZ(R.string.__res_0x7f11397d, registry, new ALambdaS920S0100000_36(this, 570));
        LLLLLLZ(R.string.__res_0x7f1173af, registry, new ALambdaS920S0100000_36(this, 571));
        LLLLLLZ(R.string.__res_0x7f1173b0, registry, new ALambdaS920S0100000_36(this, 572));
        LLLLLLZ(R.string.__res_0x7f1173ab, registry, new ALambdaS920S0100000_36(this, 573));
        LLLLLLZ(R.string.__res_0x7f112565, registry, new ALambdaS920S0100000_36(this, 574));
        LLLLLLZ(R.string.__res_0x7f112564, registry, new ALambdaS920S0100000_36(this, 575));
        super.LLLLLLLZIL(registry);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final boolean LLLLL(int i) {
        String id;
        String id2;
        String id3;
        String id4;
        String id5;
        String id6;
        if (!super.LLLLL(i)) {
            Effect item = getItem(i);
            String id7 = null;
            if (item != null) {
                id = item.getId();
            } else {
                id = null;
            }
            if (!Intrinsics.areEqual(id, "favorite_sticker_title")) {
                Effect item2 = getItem(i);
                if (item2 != null) {
                    id2 = item2.getId();
                } else {
                    id2 = null;
                }
                if (!Intrinsics.areEqual(id2, "user_used_sticker_title")) {
                    Effect item3 = getItem(i);
                    if (item3 != null) {
                        id3 = item3.getId();
                    } else {
                        id3 = null;
                    }
                    if (!Intrinsics.areEqual(id3, "user_video_play_sticker_title")) {
                        Effect item4 = getItem(i);
                        if (item4 != null) {
                            id4 = item4.getId();
                        } else {
                            id4 = null;
                        }
                        if (!Intrinsics.areEqual(id4, "user_like_sticker_title")) {
                            Effect item5 = getItem(i);
                            if (item5 != null) {
                                id5 = item5.getId();
                            } else {
                                id5 = null;
                            }
                            if (!Intrinsics.areEqual(id5, "hot_sticker_title")) {
                                Effect item6 = getItem(i);
                                if (item6 != null) {
                                    id6 = item6.getId();
                                } else {
                                    id6 = null;
                                }
                                if (!Intrinsics.areEqual(id6, "diy_template_title")) {
                                    Effect item7 = getItem(i);
                                    if (item7 != null) {
                                        id7 = item7.getId();
                                    }
                                    if (!Intrinsics.areEqual(id7, "diy_custom_title")) {
                                        return false;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void LLLLLLZ(int i, StickerAdapterManager stickerAdapterManager, final Function1 function1) {
        stickerAdapterManager.LIZ(new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.gamora.recorder.sticker.CategoryStickerAdapterImpl$registerTitle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return function1.invoke(Integer.valueOf(num.intValue()));
            }
        }, new ALambdaS135S0101000_36(i, this, 10));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1824910xTq(InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL listViewModel, C1825290xUS listViewConfigure, InterfaceC700110RRm interfaceC700110RRm, C1825260xUP optionalDependency, EffectCategoryModel effectCategoryModel, int i) {
        super(stickerDataManager, tagHandler, listViewModel, listViewConfigure, interfaceC700110RRm, optionalDependency, effectCategoryModel, i);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
    }
}
