package X;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.vr.BaseVrStateManager;
import com.bytedance.android.livesdk.player.vr.VrEffectManager$handleSeiInternalUpdateLayerStatus$2;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.videoarch.liveplayer.model.c;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS83S0210000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0ZNT, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNT extends BaseVrStateManager {
    public final LivePlayerClient LIZJ;
    public C902420ZLp LIZLLL;
    public Function0<Unit> LJ;

    public final C902420ZLp LIZLLL() {
        C902420ZLp c902420ZLp = this.LIZLLL;
        if (c902420ZLp != null) {
            return C902420ZLp.LIZ(c902420ZLp);
        }
        return null;
    }

    public C0ZNT(LivePlayerClient playerClient) {
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        this.LIZJ = playerClient;
        this.LIZLLL = new C902420ZLp(0L, null, 0L, null, null, 2047);
    }

    @Override // com.bytedance.android.livesdk.player.vr.BaseVrStateManager
    public final boolean LIZJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ(C902420ZLp c902420ZLp) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayerStatus ,effectInfo=");
        sb.append(c902420ZLp);
        sb.append("，isVrEnableNotPkOrMultiLink：default true");
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(c902420ZLp.LJIIJ, Boolean.TRUE)) {
            C0ZZ2.LIZJ("LiveVrEffect", "update LayerStatus when pk, return");
            c902420ZLp.LJIIIIZZ = !Intrinsics.areEqual(c902420ZLp.LJIIJ, r1);
        } else {
            LJI(c902420ZLp, c902420ZLp.LJIIIIZZ);
        }
    }

    public final void LJII(List<Integer> list) {
        C902420ZLp c902420ZLp;
        C902420ZLp c902420ZLp2 = this.LIZLLL;
        if (c902420ZLp2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayerStatus effectInfo:");
        sb.append(c902420ZLp2);
        sb.append(" layerStatus:");
        sb.append(list);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        if (c902420ZLp2.LIZ > 0) {
            if (list == null) {
                List<Integer> list2 = c902420ZLp2.LJIIIZ;
                if (list2 == null || list2.isEmpty()) {
                    LiveRequest liveRequest = this.LIZJ.getPlayerContext().i;
                    List<Integer> list3 = null;
                    if (liveRequest != null && (c902420ZLp = liveRequest.LJJII) != null) {
                        list3 = c902420ZLp.LJIIIZ;
                    }
                    c902420ZLp2.LJIIIZ = list3;
                }
            } else {
                c902420ZLp2.LJIIIZ = list;
            }
            LJIIIIZZ(c902420ZLp2);
            return;
        }
        C0ZZ2.LIZJ("LiveVrEffect", "last transfer type <0, fail");
    }

    public final long LJ(C902420ZLp c902420ZLp) {
        boolean z;
        long j;
        c cVar;
        LiveStreamData liveStreamData;
        String str;
        if (c902420ZLp == null) {
            return -1L;
        }
        long j2 = c902420ZLp.LIZ;
        C905480ZXj playerContext = this.LIZJ.getPlayerContext();
        String str2 = null;
        if (playerContext.D == null) {
            LiveRequest liveRequest = playerContext.i;
            if (liveRequest != null && (str = liveRequest.LIZ) != null) {
                liveStreamData = new LiveStreamData(str, "origin");
            } else {
                liveStreamData = null;
            }
            playerContext.D = liveStreamData;
        }
        LiveStreamData liveStreamData2 = playerContext.D;
        if (liveStreamData2 != null && (cVar = liveStreamData2.LIZIZ) != null) {
            str2 = cVar.LJJLIIIJLLLLLLLZ;
        }
        boolean z2 = false;
        if (str2 != null && str2.length() != 0 && Intrinsics.areEqual(str2, String.valueOf(c902420ZLp.LIZJ()))) {
            z = true;
        } else {
            z = false;
        }
        if (str2 != null && str2.length() != 0 && Intrinsics.areEqual(str2, String.valueOf(c902420ZLp.LIZIZ()))) {
            z2 = true;
        }
        if (z) {
            j = 2;
        } else if (z2) {
            j = 1;
        } else {
            j = j2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLiteModeOrStreamFormatByCurStreamId vrTransferType=");
        sb.append(j2);
        sb.append(" curStreamId=");
        sb.append(str2);
        sb.append(" streamMapping:");
        sb.append(c902420ZLp.LIZIZ);
        sb.append(" transferSixDofStreamId:");
        sb.append(c902420ZLp.LIZJ());
        sb.append(" default2dStreamId:");
        sb.append(c902420ZLp.LIZIZ());
        sb.append(" isTransferSixDofStreamPlaying=");
        sb.append(z);
        sb.append(" isDefault2dStreamPlaying=");
        sb.append(z2);
        sb.append(", liteMode:");
        sb.append(j);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        return j;
    }

    public final void LJFF(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        C902420ZLp c902420ZLp = this.LIZLLL;
        if (c902420ZLp != null && c902420ZLp != null) {
            List<Integer> listEmptyList = c902420ZLp.LJIIIZ;
            if ((listEmptyList == null && (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null) || listEmptyList.isEmpty() || !LIZJ(sei)) {
                return;
            }
            boolean zLIZ = BaseVrStateManager.LIZ(LIZIZ(sei));
            C902420ZLp c902420ZLp2 = this.LIZLLL;
            if (c902420ZLp2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleSeiInternalUpdateLayerStatus got sei,innerEffectInfo:");
                sb.append(c902420ZLp2);
                sb.append(", isVrEnable=");
                sb.append(zLIZ);
                C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
                if (c902420ZLp2.LJII != zLIZ) {
                    List<Integer> listEmptyList2 = c902420ZLp2.LJIIIZ;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listEmptyList2.isEmpty()) {
                        if (zLIZ) {
                            this.LJ = new ALambdaS83S0210000_22(c902420ZLp2, this, zLIZ, 26);
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new VrEffectManager$handleSeiInternalUpdateLayerStatus$2(c902420ZLp2, zLIZ, this, null), 3, null);
                            this.LIZJ.getEventHub().getVrEffectEvent().postValue("effect_enable_after_pk");
                        } else {
                            LJI(c902420ZLp2, zLIZ);
                            this.LJ = null;
                            this.LIZJ.getEventHub().getVrEffectEvent().postValue("effect_disable_for_pk");
                        }
                    } else {
                        C0ZZ2.LIZJ("LiveVrEffect", "lastLayerStatusInfo==null, cant change layer");
                        if (zLIZ) {
                            this.LIZJ.getEventHub().getVrEffectEvent().postValue("effect_enable_after_pk");
                        } else {
                            this.LIZJ.getEventHub().getVrEffectEvent().postValue("effect_disable_for_pk");
                        }
                    }
                    C902420ZLp c902420ZLp3 = this.LIZLLL;
                    if (c902420ZLp3 != null) {
                        c902420ZLp3.LJIIJ = Boolean.valueOf(!zLIZ);
                    }
                }
            }
        }
    }

    public final void LJI(C902420ZLp c902420ZLp, boolean z) {
        int iIntValue;
        int iIntValue2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("internalUpdateLayerStatus ,effectInfo=");
        sb.append(c902420ZLp);
        sb.append("，isVrEnableNotPkOrMultiLink：");
        sb.append(z);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        final String str = c902420ZLp.LJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        List<Integer> listListOf = c902420ZLp.LJIIIZ;
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listListOf.isEmpty()) {
            return;
        }
        long j = c902420ZLp.LIZ;
        long jLJ = LJ(this.LIZLLL);
        if (jLJ == 1) {
            str2 = "mixed";
        } else if (jLJ == 2) {
            str2 = "seperated";
        }
        if (j == 1) {
            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listListOf, 0);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(listListOf, 1);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), 0, 0, 0});
        }
        if (!z) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0, 0});
        }
        final int size = listListOf.size();
        final String str3 = "vrLayerInfo";
        final String str4 = str;
        final String str5 = str2;
        final List<Integer> list = listListOf;
        String json = GsonProtectorUtils.toJson(new Gson(), new Object(str, str4, str3, str5, list, size) { // from class: X.01dp

            @SerializedName("unic_id")
            public final String LIZ;

            @SerializedName("room_id")
            public final String LIZIZ;

            @SerializedName("type")
            public final String LIZJ;

            @SerializedName("player_stream_format")
            public final String LIZLLL;

            @SerializedName("layer_status")
            public final List<Integer> LJ;

            @SerializedName("layer_count")
            public final int LJFF;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C422201dp)) {
                    return false;
                }
                C422201dp c422201dp = (C422201dp) obj;
                return Intrinsics.areEqual(this.LIZ, c422201dp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c422201dp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c422201dp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c422201dp.LIZLLL) && Intrinsics.areEqual(this.LJ, c422201dp.LJ) && this.LJFF == c422201dp.LJFF;
            }

            public final int hashCode() {
                int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
                List<Integer> list2 = this.LJ;
                return ((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJFF;
            }

            public final String toString() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VrEffectLayerInfo(unicId=");
                sb2.append(this.LIZ);
                sb2.append(", roomId=");
                sb2.append(this.LIZIZ);
                sb2.append(", type=");
                sb2.append(this.LIZJ);
                sb2.append(", playerStreamFormat=");
                sb2.append(this.LIZLLL);
                sb2.append(", layerStatus=");
                sb2.append(this.LJ);
                sb2.append(", layerCount=");
                sb2.append(this.LJFF);
                sb2.append(')');
                return StringBuilderCache.release(sb2);
            }

            {
                Intrinsics.checkNotNullParameter(str, "unicId");
                Intrinsics.checkNotNullParameter(str4, "roomId");
                Intrinsics.checkNotNullParameter(str3, "type");
                Intrinsics.checkNotNullParameter(str5, "playerStreamFormat");
                this.LIZ = str;
                this.LIZIZ = str4;
                this.LIZJ = str3;
                this.LIZLLL = str5;
                this.LJ = list;
                this.LJFF = size;
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("do updateLayerStatus,layerFormat=");
        sb2.append(str2);
        sb2.append(",roomid=");
        sb2.append(str);
        sb2.append(",msg=");
        sb2.append(json);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb2));
        if (str.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("internalUpdateLayerStatus sendMessage message=");
            sb3.append(json);
            C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb3));
            this.LIZJ.sendMessage(40, 104, 1000000, json);
            c902420ZLp.LJII = z;
        }
        c902420ZLp.LJIIIIZZ = z;
    }
}
