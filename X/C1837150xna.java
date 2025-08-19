package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupOwnerInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.service.model.EntryDetailTemplate;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.aweme.im.service.model.EntryLimitExt;
import com.ss.android.ugc.aweme.im.service.model.Extra;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837150xna extends RecyclerView.Adapter<C1837160xnb> {
    public final AbstractC1837100xnV a;
    public List<EntryInfo> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<EntryInfo> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1837150xna(AbstractC1837100xnV abstractC1837100xnV) {
        this.a = abstractC1837100xnV;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getClass();
        EventBusWrapper.register(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getClass();
        EventBusWrapper.unregister(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d178b, parent, false);
        final AbstractC1837100xnV abstractC1837100xnV = this.a;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getRelation().LJJII();
        platformAbility.getRelation().LJJ();
        final int i2 = 27;
        final int i3 = 52;
        return new GroupEntryLimitBaseViewHolder(abstractC1837100xnV, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3, i2) { // from class: X.0xnb
            public final AbstractC1837100xnV k;
            public final View l;

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void m2() {
                GroupVerifyInfo groupVerifyInfo;
                List<EntryInfo> entryLimit;
                EntryInfo entryInfo;
                EntryLimitExt entryLimitExt;
                Integer entryType;
                AbstractC1837100xnV abstractC1837100xnV2;
                MutableLiveData<Integer> mutableLiveData;
                AbstractC1837100xnV abstractC1837100xnV3 = this.k;
                if (abstractC1837100xnV3 != null && (groupVerifyInfo = abstractC1837100xnV3.D) != null && (entryLimit = groupVerifyInfo.getEntryLimit()) != null && entryLimit.size() == 1 && (entryInfo = (EntryInfo) CollectionsKt___CollectionsKt.firstOrNull((List) entryLimit)) != null && (entryLimitExt = entryInfo.getEntryLimitExt()) != null && (entryType = entryLimitExt.getEntryType()) != null && entryType.intValue() == 4 && (abstractC1837100xnV2 = this.k) != null && (mutableLiveData = abstractC1837100xnV2.E) != null) {
                    mutableLiveData.setValue(9);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void j2(Integer num) {
                Integer value;
                AbstractC1837100xnV abstractC1837100xnV2;
                MutableLiveData<Integer> mutableLiveData;
                MutableLiveData<Integer> mutableLiveData2;
                MutableLiveData<Integer> mutableLiveData3;
                super.j2(num);
                AbstractC1837100xnV abstractC1837100xnV3 = this.k;
                if (abstractC1837100xnV3 != null && (mutableLiveData3 = abstractC1837100xnV3.E) != null) {
                    value = mutableLiveData3.getValue();
                } else {
                    value = null;
                }
                if (num != null) {
                    if ((num.intValue() == 1 || num.intValue() == 2) && value != null) {
                        if (value.intValue() == 7821) {
                            AbstractC1837100xnV abstractC1837100xnV4 = this.k;
                            if (abstractC1837100xnV4 != null && (mutableLiveData2 = abstractC1837100xnV4.E) != null) {
                                mutableLiveData2.setValue(9);
                                return;
                            }
                            return;
                        }
                        if (value.intValue() != 7840 || (abstractC1837100xnV2 = this.k) == null || (mutableLiveData = abstractC1837100xnV2.E) == null) {
                            return;
                        }
                        mutableLiveData.setValue(1);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void o2(boolean z) {
                int i4;
                int i5;
                ImageView imageView = this.d;
                if (imageView != null) {
                    if (z) {
                        i4 = R.drawable.__res_0x7f082b90;
                    } else {
                        i4 = R.drawable.__res_0x7f082ecc;
                    }
                    Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), i4);
                    if (drawable != null) {
                        Context context = this.itemView.getContext();
                        if (z) {
                            i5 = R.color.__res_0x7f060eaf;
                        } else {
                            i5 = R.color.__res_0x7f060e9f;
                        }
                        DrawableCompat.setTintList(drawable, ContextCompat.getColorStateList(context, i5));
                    } else {
                        drawable = null;
                    }
                    imageView.setImageDrawable(drawable);
                }
                DuxTextView duxTextView = this.e;
                if (duxTextView != null) {
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060ea7));
                }
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void l2(EntryLimitExt limit) {
                EntryDetailTemplate entryDetailTemplate;
                String followType;
                String name;
                Extra extra;
                Intrinsics.checkNotNullParameter(limit, "limit");
                List<EntryDetailTemplate> entryDetailTemplate2 = limit.getEntryDetailTemplate();
                Integer key = null;
                if (entryDetailTemplate2 != null) {
                    entryDetailTemplate = (EntryDetailTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) entryDetailTemplate2);
                } else {
                    entryDetailTemplate = null;
                }
                String entryDetail = limit.getEntryDetail();
                DuxTextView duxTextView = this.f;
                if (duxTextView != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                }
                if (entryDetailTemplate != null && (extra = entryDetailTemplate.getExtra()) != null) {
                    followType = extra.getFollowType();
                } else {
                    followType = null;
                }
                if (Intrinsics.areEqual(followType, "0")) {
                    DuxTextView duxTextView2 = this.f;
                    if (duxTextView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxTextView2);
                    }
                    DuxTextView duxTextView3 = this.f;
                    if (duxTextView3 != null) {
                        duxTextView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060976));
                    }
                    DuxTextView duxTextView4 = this.f;
                    if (duxTextView4 != null) {
                        duxTextView4.setText(this.itemView.getContext().getString(R.string.__res_0x7f113f46));
                    }
                }
                DuxTextView duxTextView5 = this.e;
                if (duxTextView5 != null) {
                    if (entryDetailTemplate != null) {
                        name = entryDetailTemplate.getName();
                        key = entryDetailTemplate.getKey();
                    } else {
                        name = null;
                    }
                    duxTextView5.setText(GroupEntryLimitBaseViewHolder.k2(entryDetail, key, name, false));
                }
                DuxTextView duxTextView6 = this.f;
                if (duxTextView6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS26S0200000_13(this, entryDetailTemplate, 48));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "group_enter_confirm_dialog", i3, i2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.k = abstractC1837100xnV;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k9u);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.adapter.viewholder.GroupEntryLimitBaseViewHolder
            public final void h2(EntryInfo entryInfo, String str, String str2, Boolean bool) {
                Integer entryType;
                DuxTextView duxTextView;
                super.h2(entryInfo, str, str2, bool);
                if (entryInfo != null) {
                    EntryLimitExt entryLimitExt = entryInfo.getEntryLimitExt();
                    int i4 = 0;
                    if (entryLimitExt != null && (entryType = entryLimitExt.getEntryType()) != null && entryType.intValue() == 11 && 1 != 0 && (duxTextView = this.f) != null) {
                        duxTextView.setVisibility(8);
                    }
                    if (bool != null) {
                        bool.booleanValue();
                        View view = this.l;
                        if (bool.booleanValue()) {
                            i4 = 8;
                        }
                        view.setVisibility(i4);
                    }
                }
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        GroupOwnerInfo groupOwner;
        EntryInfo entryInfo;
        String ownerUid;
        EntryInfo entryInfo2;
        String ownerUid2;
        GroupVerifyInfo groupVerifyInfo;
        GroupEntryLimitBaseViewHolder holder = (GroupEntryLimitBaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<EntryInfo> list = this.b;
        if (list != null && list.size() > i) {
            AbstractC1837100xnV abstractC1837100xnV = this.a;
            String ownerSecUid = null;
            if (abstractC1837100xnV != null && (groupVerifyInfo = abstractC1837100xnV.D) != null) {
                groupOwner = groupVerifyInfo.getGroupOwner();
            } else {
                groupOwner = null;
            }
            List<EntryInfo> list2 = this.b;
            if (list2 != null && list2.size() == i + 1) {
                List<EntryInfo> list3 = this.b;
                if (list3 != null) {
                    entryInfo2 = list3.get(i);
                } else {
                    entryInfo2 = null;
                }
                if (groupOwner != null) {
                    ownerUid2 = groupOwner.getOwnerUid();
                    ownerSecUid = groupOwner.getOwnerSecUid();
                } else {
                    ownerUid2 = null;
                }
                holder.h2(entryInfo2, ownerUid2, ownerSecUid, Boolean.TRUE);
                return;
            }
            List<EntryInfo> list4 = this.b;
            if (list4 != null) {
                entryInfo = list4.get(i);
            } else {
                entryInfo = null;
            }
            if (groupOwner != null) {
                ownerUid = groupOwner.getOwnerUid();
                ownerSecUid = groupOwner.getOwnerSecUid();
            } else {
                ownerUid = null;
            }
            holder.h2(entryInfo, ownerUid, ownerSecUid, Boolean.FALSE);
        }
    }
}
