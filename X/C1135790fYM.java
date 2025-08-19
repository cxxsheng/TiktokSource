package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean;
import com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter;
import com.ss.android.ugc.campaign.coin.fusion.FusionCoinAdapterImpl;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135790fYM implements IFusionCoinAdapter {
    public static final C1135790fYM LIZIZ = new C1135790fYM();
    public final /* synthetic */ IFusionCoinAdapter LIZ;

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void activePendant(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.activePendant(callback);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void closePendant() {
        this.LIZ.closePendant();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void dealCoinConf(C1107600eot c1107600eot, C1107670ep0 c1107670ep0) {
        this.LIZ.dealCoinConf(c1107600eot, c1107670ep0);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void doOriginClick(Context context) {
        this.LIZ.doOriginClick(context);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void doneTask(boolean z, Function1<? super FusionCoinAdapterBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.doneTask(z, callback);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final List<String> getAvoidCountVideoList() {
        return this.LIZ.getAvoidCountVideoList();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final Pair<Float, Float> getNowPositionXY() {
        return this.LIZ.getNowPositionXY();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final List<String> getPageList() {
        return this.LIZ.getPageList();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void notifyPositionChange(float f, float f2) {
        this.LIZ.notifyPositionChange(f, f2);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void openSchemaDialog(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ.openSchemaDialog(schema);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportOldPendantClickEvent(boolean z, Object obj) {
        this.LIZ.reportOldPendantClickEvent(z, obj);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportOldPendantShowEvent(boolean z, Object obj) {
        this.LIZ.reportOldPendantShowEvent(z, obj);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportSubPendantClickEvent(String str) {
        this.LIZ.reportSubPendantClickEvent(str);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void reportSubPendantShowEvent(String str) {
        this.LIZ.reportSubPendantShowEvent(str);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void requestPendantData(Function1<? super FusionCoinAdapterBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.requestPendantData(callback);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void setNotActivate(boolean z) {
        this.LIZ.setNotActivate(z);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionCoinAdapter
    public final void updatePendantData(Object obj, Function1<? super FusionCoinAdapterBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.updatePendantData(obj, callback);
    }

    public C1135790fYM() {
        IFusionCoinAdapter iFusionCoinAdapterLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFusionCoinAdapter.class, false);
        if (serviceFromMap != null) {
            iFusionCoinAdapterLIZ = (IFusionCoinAdapter) serviceFromMap;
        } else {
            iFusionCoinAdapterLIZ = FusionCoinAdapterImpl.LIZ();
        }
        this.LIZ = iFusionCoinAdapterLIZ;
    }
}
