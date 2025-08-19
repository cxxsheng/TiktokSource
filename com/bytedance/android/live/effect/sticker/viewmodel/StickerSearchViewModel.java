package com.bytedance.android.live.effect.sticker.viewmodel;

import X.AbstractC1432720nHH;
import X.AbstractC1432810nHQ;
import X.C1432580nH3;
import X.C1606450rnU;
import X.C951570alE;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class StickerSearchViewModel extends AbstractC1432810nHQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5791m;
    public final LiveEffectContextFactoryDelegate$Type c;
    public final LiveEffectScene d;
    public final String e;
    public final MutableLiveData<AbstractC1432720nHH<SearchEffectModel, C1432580nH3>> f;
    public final MutableLiveData<String> g;
    public final MutableLiveData<SearchStatus> h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SearchStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchStatus[] $VALUES;
        public static final SearchStatus None;
        public static final SearchStatus SearchFinish;
        public static final SearchStatus Searching;

        public static EnumEntries<SearchStatus> getEntries() {
            return $ENTRIES;
        }

        public static SearchStatus[] values() {
            return (SearchStatus[]) $VALUES.clone();
        }

        static {
            SearchStatus searchStatus = new SearchStatus("None", 0);
            None = searchStatus;
            SearchStatus searchStatus2 = new SearchStatus("Searching", 1);
            Searching = searchStatus2;
            SearchStatus searchStatus3 = new SearchStatus("SearchFinish", 2);
            SearchFinish = searchStatus3;
            SearchStatus[] searchStatusArr = {searchStatus, searchStatus2, searchStatus3};
            $VALUES = searchStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchStatusArr);
        }

        public static SearchStatus valueOf(String str) {
            return (SearchStatus) Enum.valueOf(SearchStatus.class, str);
        }

        public SearchStatus(String str, int i) {
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerSearchViewModel.class, "tabViewClearContentEvent", "getTabViewClearContentEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerSearchViewModel.class, "tabViewCoverClickEvent", "getTabViewCoverClickEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerSearchViewModel.class, "tabViewSearchFailEvent", "getTabViewSearchFailEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StickerSearchViewModel.class, "tabViewKeywordClickEvent", "getTabViewKeywordClickEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        f5791m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public StickerSearchViewModel(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.c = type;
        this.d = scene;
        this.e = panel;
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>(SearchStatus.None);
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.k = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.l = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    }
}
