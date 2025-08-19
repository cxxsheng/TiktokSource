package com.bytedance.android.ec.hybrid.list.holder;

import X.C0CX7;
import X.InterfaceC586780Mt7;
import X.InterfaceC590130MyW;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.ICacheDataGetter;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.entity.dto.ImageConfig;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public abstract class BaseViewHolder extends RecyclerView.ViewHolder implements IHybridListViewHolder {
    public IHybridListViewHolder.ECCardPlayState a;
    public AbilityManager b;
    public ECHybridListItemVO c;
    public ECHybridListItemVO d;
    public ECHybridListVO.ECHybridListItemConfig e;
    public boolean f;
    public ECHybridListAdapter g;
    public Boolean h;
    public Long i;
    public Long j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5309m;
    public boolean n;
    public PreloadStatus o;

    public void h2() {
    }

    public void i2(Map map) {
    }

    public void j2() {
    }

    public void k2(C0CX7 extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
    }

    public abstract boolean needScrollEvent();

    public boolean xmlFromPreload() {
        return false;
    }

    public final AbilityManager getAbilityManager() {
        return this.b;
    }

    public final ECHybridListAdapter getAdapter() {
        return this.g;
    }

    public final boolean getCatchNoBind() {
        return this.n;
    }

    public final Long getCreateHolderEnd() {
        return this.j;
    }

    public final Long getCreateHolderStart() {
        return this.i;
    }

    public final boolean getFirstViewHolderBind() {
        return this.f5309m;
    }

    public final ECHybridListVO.ECHybridListItemConfig getItemConfig() {
        return this.e;
    }

    public final ECHybridListItemVO getItemData() {
        return this.c;
    }

    public final ECHybridListItemVO getLastItemData() {
        return this.d;
    }

    public final IHybridListViewHolder.ECCardPlayState getPlayState() {
        return this.a;
    }

    public final PreloadStatus getPreloadStatus() {
        return this.o;
    }

    public final Boolean isBound() {
        return this.h;
    }

    public final boolean isShowing() {
        return this.f;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void lifeCycleOnPause() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnPause(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void lifeCycleOnResume() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnResume(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void lifeCycleOnStart() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnStart(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void lifeCycleOnStop() {
        IHybridListViewHolder.DefaultImpls.lifeCycleOnStop(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onCreate() {
        IHybridListViewHolder.DefaultImpls.onCreate(this);
    }

    public void onHide() {
        IHybridListViewHolder.DefaultImpls.onHide(this);
    }

    public void onShow() {
        IHybridListViewHolder.DefaultImpls.onShow(this);
    }

    public void stopVideo() {
        this.a = IHybridListViewHolder.ECCardPlayState.IDLE;
    }

    public void onUnbind() {
        this.d = this.c;
        this.a = IHybridListViewHolder.ECCardPlayState.IDLE;
        this.h = Boolean.FALSE;
    }

    public void onVideoComplete() {
        InterfaceC590130MyW interfaceC590130MyW;
        this.a = IHybridListViewHolder.ECCardPlayState.IDLE;
        AbilityManager abilityManager = this.b;
        if (abilityManager != null && (interfaceC590130MyW = (InterfaceC590130MyW) abilityManager.getAbility(InterfaceC590130MyW.class)) != null) {
            interfaceC590130MyW.iC(getAdapterPosition());
        }
    }

    public void onRelease() {
        Object obj;
        ECHybridListItemVO eCHybridListItemVO;
        IHybridListViewHolder.DefaultImpls.onRelease(this);
        if (ECHybridSettings.LIZIZ()) {
            ECHybridListItemVO eCHybridListItemVO2 = this.c;
            if (eCHybridListItemVO2 != null) {
                obj = eCHybridListItemVO2.P;
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, this) && (eCHybridListItemVO = this.c) != null) {
                eCHybridListItemVO.P = null;
            }
            this.c = null;
            this.e = null;
        }
    }

    public final double getExposurePercent() {
        Rect rect = new Rect();
        if (!this.itemView.getLocalVisibleRect(rect)) {
            return 0.0d;
        }
        double height = this.itemView.getHeight();
        double width = this.itemView.getWidth();
        double d = rect.left;
        double d2 = rect.top;
        double d3 = rect.right;
        double d4 = rect.bottom;
        if (d == 0.0d) {
            if (d3 == width) {
                if (d2 == 0.0d) {
                    if (d4 == height) {
                        return 1.0d;
                    }
                } else {
                    d4 = height - d2;
                }
                return d4 / height;
            }
            return d3 / width;
        }
        return (width - d) / width;
    }

    public final Pair<String, String> imageTags() {
        String bizTag;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ;
        ImageConfig imageConfig;
        String sceneTag;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ2;
        ImageConfig imageConfig2;
        ECHybridListItemVO eCHybridListItemVO = this.c;
        String str = null;
        if (eCHybridListItemVO == null || (eCNAMallCardExtraLIZJ2 = eCHybridListItemVO.LIZJ()) == null || (imageConfig2 = eCNAMallCardExtraLIZJ2.getImageConfig()) == null || (bizTag = imageConfig2.getBizTag()) == null || !(!StringsKt__StringsKt.isBlank(bizTag))) {
            bizTag = null;
        }
        ECHybridListItemVO eCHybridListItemVO2 = this.c;
        if (eCHybridListItemVO2 != null && (eCNAMallCardExtraLIZJ = eCHybridListItemVO2.LIZJ()) != null && (imageConfig = eCNAMallCardExtraLIZJ.getImageConfig()) != null && (sceneTag = imageConfig.getSceneTag()) != null && (!StringsKt__StringsKt.isBlank(sceneTag))) {
            str = sceneTag;
        }
        return TuplesKt.to(bizTag, str);
    }

    public final void catchNoBind(boolean z) {
        this.n = z;
    }

    public final void setAbilityManager(AbilityManager abilityManager) {
        this.b = abilityManager;
    }

    public final void setAdapter(ECHybridListAdapter eCHybridListAdapter) {
        this.g = eCHybridListAdapter;
    }

    public final void setCatchNoBind(boolean z) {
        this.n = z;
    }

    public final void setFirstViewHolderBind(boolean z) {
        this.f5309m = z;
    }

    public final void setItemConfig(ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        this.e = eCHybridListItemConfig;
    }

    public final void setItemData(ECHybridListItemVO eCHybridListItemVO) {
        this.c = eCHybridListItemVO;
    }

    public final void setLastItemData(ECHybridListItemVO eCHybridListItemVO) {
        this.d = eCHybridListItemVO;
    }

    public final void setShowing(boolean z) {
        this.f = z;
    }

    public void LLLILZLLLI(Long l) {
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
    }

    public final void setPlayState(IHybridListViewHolder.ECCardPlayState eCCardPlayState) {
        Intrinsics.checkNotNullParameter(eCCardPlayState, "<set-?>");
        this.a = eCCardPlayState;
    }

    public View tryFindElementByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void setPreLoadStatus(PreloadStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        IHybridListViewHolder.DefaultImpls.setPreLoadStatus(this, status);
        this.o = status;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = IHybridListViewHolder.ECCardPlayState.IDLE;
        this.l = -1;
        this.f5309m = true;
    }

    public final double getExposurePercentByY(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        float y = this.itemView.getY();
        int measuredHeight = this.itemView.getMeasuredHeight();
        int measuredHeight2 = recyclerView.getMeasuredHeight();
        if (y < 0.0f) {
            float f = measuredHeight;
            return (y + f) / f;
        }
        if (y + measuredHeight > measuredHeight2) {
            return (r1 - y) / r2;
        }
        return 1.0d;
    }

    public void onListScrollStateChange(int i, double d) {
        IHybridListViewHolder.DefaultImpls.onListScrollStateChange(this, i, d);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveCustomCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.onReceiveCustomCardEvent(this, str, map);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveGlobalCardEvent(String str, Map<String, ? extends Object> map) {
        IHybridListViewHolder.DefaultImpls.onReceiveGlobalCardEvent(this, str, map);
    }

    public final void createTiming(long j, long j2) {
        this.i = Long.valueOf(j);
        this.j = Long.valueOf(j2);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void sendCustomCardEvent(String eventName, Map<String, ? extends Object> map) {
        InterfaceC586780Mt7 interfaceC586780Mt7;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AbilityManager abilityManager = this.b;
        if (abilityManager != null && (interfaceC586780Mt7 = (InterfaceC586780Mt7) abilityManager.getAbility(InterfaceC586780Mt7.class)) != null) {
            interfaceC586780Mt7.bS(this, eventName, map);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void sendGlobalCardEvent(String eventName, Map<String, ? extends Object> map) {
        InterfaceC586780Mt7 interfaceC586780Mt7;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AbilityManager abilityManager = this.b;
        if (abilityManager != null && (interfaceC586780Mt7 = (InterfaceC586780Mt7) abilityManager.getAbility(InterfaceC586780Mt7.class)) != null) {
            interfaceC586780Mt7.H9(this, eventName, map);
        }
    }

    public void onListScroll(int i, int i2, double d) {
        IHybridListViewHolder.DefaultImpls.onListScroll(this, i, i2, d);
    }

    public void onPageVisibleChange(boolean z, String str, String str2) {
        IHybridListViewHolder.DefaultImpls.onPageVisibleChange(this, z, str, str2);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void preLoad(String str, Integer num, Function0<Unit> function0) {
        IHybridListViewHolder.DefaultImpls.preLoad(this, str, num, function0);
    }

    public void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        IHybridListViewHolder.DefaultImpls.onBind(this, obj, itemId, eCHybridListItemConfig);
        this.f5309m = false;
        this.h = Boolean.TRUE;
        this.itemView.setTranslationX(0.0f);
    }

    public final Object getCachedApiResponse(String apiKey, String str, String str2, String str3) {
        ICacheDataGetter iCacheDataGetter;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        String str4 = null;
        try {
            AbilityManager abilityManager = this.b;
            if (abilityManager != null && (iCacheDataGetter = (ICacheDataGetter) abilityManager.getAbility(ICacheDataGetter.class)) != null) {
                String cacheDataByKey = iCacheDataGetter.getCacheDataByKey(apiKey);
                if (cacheDataByKey != null) {
                    try {
                        JsonObject jsonObject = (JsonObject) ECHybridGsonUtil.INSTANCE.getGson().fromJson(cacheDataByKey, JsonObject.class);
                        if (jsonObject != null && (jsonElement = jsonObject.get(str)) != null) {
                            if (str2 != null) {
                                if (jsonElement.isJsonObject() && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get(str2)) != null) {
                                    if (str3 != null) {
                                        if (jsonElement2.isJsonObject()) {
                                            return jsonElement2.getAsJsonObject().get(str3);
                                        }
                                        return cacheDataByKey;
                                    }
                                    return jsonElement2.toString();
                                }
                                return cacheDataByKey;
                            }
                            return jsonElement.toString();
                        }
                        return cacheDataByKey;
                    } catch (Exception e) {
                        e = e;
                        str4 = cacheDataByKey;
                        CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.hol.BaseViewHolder", "gcacapires1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "ECHybridList: getCachedApiResponse");
                        return str4;
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }
}
