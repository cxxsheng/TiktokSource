package X;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.PlayerBlockWrapper;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330320CqR {
    public final InterfaceC330420Cqb LIZ;
    public final SparseArray<PlayerBlockWrapper> LIZIZ;
    public final SparseBooleanArray LIZJ;
    public boolean LIZLLL;
    public Boolean LJ;

    public final Boolean LIZ() {
        if (ECSettingKeys.getPDP_FIX_VIDEO_LIVE_AUDIO_CONFLICT() && this.LIZ.LQ() && !this.LIZLLL) {
            Map<String, Boolean> map = C329320Cop.LJIILJJIL;
            if (C329330Coq.LIZIZ()) {
                this.LIZ.getAnchorV4VM().tl1().getClass();
                if (Intrinsics.areEqual(C329320Cop.LJIIIZ(), Boolean.FALSE)) {
                    return Boolean.TRUE;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final boolean LJFF(int i) {
        boolean z = this.LIZJ.get(i, true);
        this.LIZJ.put(i, false);
        return z;
    }

    public final void LJI(int i) {
        PlayerBlockWrapper playerBlockWrapper = this.LIZIZ.get(i);
        if (playerBlockWrapper != null) {
            playerBlockWrapper.LJ = "click_tab";
        }
    }

    public C330320CqR(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.LIZ = headAbility;
        this.LIZIZ = new SparseArray<>();
        this.LIZJ = new SparseBooleanArray();
    }

    public final Integer LIZJ(PlayerBlock playerBlock) {
        Object tag;
        if (playerBlock != null) {
            tag = playerBlock.getTag(R.id.gzu);
        } else {
            tag = null;
        }
        if (!(tag instanceof Integer)) {
            return null;
        }
        return (Integer) tag;
    }

    public final C329630CpK LIZLLL(int i) {
        VideoModel videoData;
        C329630CpK c329630CpK;
        PlayerBlockWrapper playerBlockWrapper = this.LIZIZ.get(i);
        if (playerBlockWrapper == null || (c329630CpK = playerBlockWrapper.LIZIZ) == null) {
            AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
            if (anchorV4HeadV2VORS == null || (videoData = anchorV4HeadV2VORS.getVideoData(i, null)) == null) {
                return null;
            }
            PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
            PlayerViewScene playerViewScene = PlayerViewScene.SCENE_PRODUCT_VIDEO;
            playAbilityUtil.getClass();
            return PlayAbilityUtil.LIZ(videoData, playerViewScene);
        }
        return c329630CpK;
    }

    public final PlayerBlock LIZIZ(final int i) {
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        VideoModel video;
        boolean zLIZ;
        PlayerBlock playerBlock;
        Integer numValueOf;
        ECUrlModel remote;
        AVScene aVScene;
        VideoModel video2;
        VideoModel video3;
        C331000CrX multiPreview;
        List<C330960CrT> listLIZ;
        C330960CrT c330960CrT;
        HeaderContentModel headerContentModelLIZ;
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
        if (anchorV4HeadV2VORS == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) == null) {
            return null;
        }
        HeaderMediaModel media = headerContentModel.getMedia();
        if (media == null && ((multiPreview = headerContentModel.getMultiPreview()) == null || (listLIZ = multiPreview.LIZ()) == null || (c330960CrT = (C330960CrT) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) == null || (headerContentModelLIZ = c330960CrT.LIZ()) == null || (media = headerContentModelLIZ.getMedia()) == null)) {
            return null;
        }
        HeaderMediaModel media2 = headerContentModel.getMedia();
        if ((media2 == null || (video = media2.getVideo()) == null) && (video = media.getVideo()) == null) {
            return null;
        }
        PlayerBlockWrapper playerBlockWrapper = this.LIZIZ.get(i);
        if (playerBlockWrapper == null || (playerBlock = playerBlockWrapper.LIZ) == null) {
            PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
            PlayerViewScene playerViewScene = PlayerViewScene.SCENE_PRODUCT_VIDEO;
            playAbilityUtil.getClass();
            C329630CpK c329630CpKLIZ = PlayAbilityUtil.LIZ(video, playerViewScene);
            Context context = this.LIZ.getContext();
            final C331230Cru logAbility = this.LIZ.getLogAbility();
            logAbility.getClass();
            InterfaceC329470Cp4 interfaceC329470Cp4 = new InterfaceC329470Cp4(i) { // from class: X.0Crw
                public final Map<String, String> LIZ;

                @Override // X.InterfaceC329470Cp4
                public void LIZIZ(C329630CpK c329630CpK, String str) {
                }

                @Override // X.InterfaceC329470Cp4
                public void LIZJ(C329630CpK c329630CpK, String str) {
                }

                @Override // X.InterfaceC329470Cp4
                public void LJIIJJI(boolean z) {
                }

                public void LJIJ(boolean z) {
                }

                @Override // X.InterfaceC329470Cp4
                public void LJIIIIZZ(String str) {
                    this.LIZIZ.LJIIIZ(str);
                }

                @Override // X.InterfaceC329470Cp4
                public void LJFF(String fromEntrance) {
                    Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                    C331230Cru c331230Cru = this.LIZIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C331230Cru c331230Cru2 = this.LIZIZ;
                    linkedHashMap.putAll(this.LIZ);
                    linkedHashMap.putAll(c331230Cru2.LIZIZ());
                    linkedHashMap.put("from_entrance", fromEntrance);
                    c331230Cru.LIZ("pd_video_pause", linkedHashMap, false, true, "", null, null, null);
                }

                @Override // X.InterfaceC329470Cp4
                public void LJ(long j, String fromEntrance) {
                    Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                }

                {
                    List<HeaderContentModel> cells2;
                    HeaderContentModel headerContentModel2;
                    Map<String, String> track;
                    AnchorV4HeadV2VO anchorV4HeadV2VORS2 = this.LIZIZ.LIZ.rS();
                    this.LIZ = (anchorV4HeadV2VORS2 == null || (cells2 = anchorV4HeadV2VORS2.getCells()) == null || (headerContentModel2 = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells2, i)) == null || (track = headerContentModel2.getTrack()) == null) ? MapsKt__MapsKt.emptyMap() : track;
                }

                @Override // X.InterfaceC329470Cp4
                public void LIZLLL(String fromEntrance, String videoType, String str) {
                    Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                    Intrinsics.checkNotNullParameter(videoType, "videoType");
                    C331230Cru c331230Cru = this.LIZIZ;
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_type", "slide"));
                    C331230Cru c331230Cru2 = this.LIZIZ;
                    mapMutableMapOf.putAll(this.LIZ);
                    mapMutableMapOf.putAll(c331230Cru2.LIZIZ());
                    TuplesKt.to("from_entrance", fromEntrance);
                    c331230Cru.LIZ("pd_video_progress_bar", mapMutableMapOf, false, true, "", null, null, null);
                }

                @Override // X.InterfaceC329470Cp4
                public void LJIIJ(String str, String str2, Integer num) {
                    C331230Cru c331230Cru = this.LIZIZ;
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", str), TuplesKt.to("pd_headvideo_size", str2), TuplesKt.to("video_source_type", String.valueOf(num)));
                    C331230Cru c331230Cru2 = this.LIZIZ;
                    mapMutableMapOf.putAll(this.LIZ);
                    mapMutableMapOf.putAll(c331230Cru2.LIZIZ());
                    c331230Cru.LIZ("pd_main_video_click", mapMutableMapOf, false, true, "", null, null, null);
                }

                @Override // X.InterfaceC329470Cp4
                public void LJII(String fromEntrance, String entranceMethod, String str, Integer num, String str2, String str3) {
                    Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
                    Intrinsics.checkNotNullParameter(entranceMethod, "entranceMethod");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(fromEntrance);
                    sb.append('_');
                    sb.append(str3);
                    String strRelease = StringBuilderCache.release(sb);
                    int i2 = !this.LIZIZ.LIZIZ.contains(strRelease) ? 1 : 0;
                    if (str3 != null) {
                        this.LIZIZ.LIZIZ.add(strRelease);
                    }
                    C331230Cru c331230Cru = this.LIZIZ;
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_method", entranceMethod), TuplesKt.to("pd_headvideo_size", str), TuplesKt.to("video_source_type", String.valueOf(num)), TuplesKt.to("video_id", str3), TuplesKt.to("is_first", Integer.valueOf(i2)));
                    C331230Cru c331230Cru2 = this.LIZIZ;
                    mapMutableMapOf.putAll(this.LIZ);
                    mapMutableMapOf.putAll(c331230Cru2.LIZIZ());
                    mapMutableMapOf.put("from_entrance", fromEntrance);
                    c331230Cru.LIZ("pd_video_play", mapMutableMapOf, false, true, "", this.LIZIZ.LIZ.getRecyclerView(), "a1.b8094.c0645.d057069", null);
                }

                @Override // X.InterfaceC329470Cp4
                public void LJI(String playMethod, String type, long j, String stopType, Integer num, String str, String str2, boolean z, String str3) {
                    String str4;
                    Intrinsics.checkNotNullParameter(playMethod, "playMethod");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(stopType, "stopType");
                    C331230Cru c331230Cru = this.LIZIZ;
                    Pair[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("entrance_method", playMethod);
                    pairArr[1] = TuplesKt.to("type", type);
                    pairArr[2] = TuplesKt.to("duration", Long.valueOf(j));
                    pairArr[3] = TuplesKt.to("stop_type", stopType);
                    pairArr[4] = TuplesKt.to("video_source_type", String.valueOf(num));
                    pairArr[5] = TuplesKt.to("video_id", str2);
                    if (z) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    pairArr[6] = TuplesKt.to("is_play_over", str4);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    C331230Cru c331230Cru2 = this.LIZIZ;
                    mapMutableMapOf.putAll(this.LIZ);
                    mapMutableMapOf.putAll(c331230Cru2.LIZIZ());
                    mapMutableMapOf.put("from_entrance", str3);
                    c331230Cru.LIZ("pd_video_play_time", mapMutableMapOf, false, true, "", null, null, null);
                }
            };
            if (C335350CyY.LIZ()) {
                zLIZ = C330340CqT.LIZ(this.LIZ, i, c329630CpKLIZ.LJIIIZ(), c329630CpKLIZ.LIZJ());
            } else {
                boolean zLJII = this.LIZ.LJII();
                boolean z = C329630CpK.LJ;
                boolean zAreEqual = Intrinsics.areEqual(c329630CpKLIZ.LJIIIIZZ(null), "3_4");
                boolean zAreEqual2 = Intrinsics.areEqual(c329630CpKLIZ.LJIIIIZZ(null), "1_1");
                if (!zLJII ? !zAreEqual2 : !zAreEqual) {
                    zLIZ = false;
                } else {
                    zLIZ = true;
                }
            }
            playerBlock = playerBlock;
            PlayerBlock playerBlock2 = new PlayerBlock(context, null, interfaceC329470Cp4, true, zLIZ, true, 182);
            float dpFloat = DimensUtilKt.getDpFloat(79);
            int iRP = this.LIZ.RP();
            float fLIZ = C330360CqV.LIZ(iRP, 0);
            if (iRP != 1 ? !(iRP < 2 || i != 0 || this.LIZ.ob()) : !this.LIZ.ob()) {
                dpFloat *= fLIZ;
            }
            if (dpFloat > 0.0f) {
                numValueOf = Integer.valueOf((int) dpFloat);
            } else {
                numValueOf = null;
            }
            playerBlock.LJIILIIL(numValueOf, true);
            playerBlock.setCollisionNegotiator((C329450Cp2) this.LIZ.getAnchorV4VM().Z.getValue());
            playerBlock.LJIIZILJ(this.LIZ.getAnchorV4VM().tl1(), new InterfaceC329440Cp1() { // from class: X.0CqU
                @Override // X.InterfaceC329440Cp1
                public final void LIZIZ() {
                    this.LIZ.LIZLLL = true;
                }

                @Override // X.InterfaceC329440Cp1
                public final boolean isExpanded() {
                    return this.LIZ.LIZ.isExpanded();
                }

                @Override // X.InterfaceC329440Cp1
                public final boolean isFullScreen() {
                    return this.LIZ.LIZ.LQ();
                }

                @Override // X.InterfaceC329440Cp1
                public final Boolean LIZ(Boolean bool, Boolean bool2, boolean z2) {
                    if (C331160Crn.LIZ) {
                        if (bool2 != null) {
                            this.LIZ.LJ = bool2;
                        }
                        return Boolean.valueOf(this.LIZ.LJ(bool, z2));
                    }
                    Boolean boolLIZ = this.LIZ.LIZ();
                    if (boolLIZ != null) {
                        return Boolean.valueOf(boolLIZ.booleanValue());
                    }
                    return null;
                }
            });
            PlayerViewScene playerViewScene2 = c329630CpKLIZ.LIZJ;
            if (playerViewScene2 != null) {
                playerBlock.G = playerViewScene2;
            }
            ImageModel posterImage = video.getPosterImage();
            if (posterImage != null) {
                remote = posterImage.getRemote();
            } else {
                remote = null;
            }
            if (media.getPreviewType() == 1 && (video3 = media.getVideo()) != null && video3.getPlayMeta() != null) {
                aVScene = AVScene.PDP_HEADER_KOL_OPT;
            } else if (media.getPreviewType() == 1 && ((video2 = media.getVideo()) == null || video2.getPlayMeta() == null)) {
                aVScene = AVScene.PDP_HEADER_KOL;
            } else {
                aVScene = AVScene.CONTENT_PRODUCT_DETAIL_HEADER;
            }
            PlayerBlock.LJIIIZ(playerBlock, c329630CpKLIZ, remote, false, aVScene, null, null, 48);
            playerBlock.setTag(R.id.gzu, Integer.valueOf(i));
            this.LIZIZ.put(i, new PlayerBlockWrapper(playerBlock, c329630CpKLIZ, headerContentModel));
        }
        return playerBlock;
    }

    public final boolean LJ(Boolean bool, boolean z) {
        Boolean boolLIZ = LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        Boolean bool2 = this.LJ;
        if (bool2 != null) {
            boolean zBooleanValue = bool2.booleanValue();
            if (!this.LIZLLL) {
                return zBooleanValue;
            }
        }
        if (this.LIZ.LQ()) {
            if (bool != null) {
                return bool.booleanValue();
            }
            return z;
        }
        if (this.LIZLLL) {
            if (bool == null) {
                return z;
            }
            return bool.booleanValue();
        }
        return true;
    }
}
