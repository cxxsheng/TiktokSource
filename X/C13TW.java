package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.ClipLocalVideoKeyOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.horizon.experiment.HorizonVideoSRExperiment;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13TW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13TW implements InterfaceC20076613aD {
    public final Video a;
    public final Aweme b;
    public final HashMap<String, Object> c;
    public final C13ZW d;

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ List LIZ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ void LIZLLL() {
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String LJII() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final /* synthetic */ String getSubTag() {
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final C13ZW LJ() {
        return this.d;
    }

    @Override // X.InterfaceC20076613aD
    public final HashMap<String, Object> LJFF() {
        return this.c;
    }

    @Override // X.InterfaceC20076613aD
    public final long LIZJ() {
        return this.a.cdnUrlExpired;
    }

    @Override // X.InterfaceC20076613aD
    public final long getDuration() {
        return this.a.getDuration();
    }

    @Override // X.InterfaceC20076613aD
    public final String getRatio() {
        return this.a.getRatio();
    }

    @Override // X.InterfaceC20076613aD
    public final InterfaceC20084013bP getVideoModel() {
        return new C20055613Sl(this.a);
    }

    @Override // X.InterfaceC20076613aD
    public final String getAwemeId() {
        Aweme aweme = this.b;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // X.InterfaceC20076613aD
    public final List<InterfaceC20079613ah> LJI() {
        ArrayList arrayList = new ArrayList();
        List<BitRate> bitRate = this.a.getBitRate();
        if (bitRate != null && bitRate.size() != 0) {
            for (final BitRate bitRate2 : bitRate) {
                final UrlModel playAddr = bitRate2.getPlayAddr();
                arrayList.add(new InterfaceC20079613ah() { // from class: X.13Sw
                    @Override // X.InterfaceC20079613ah
                    public final /* synthetic */ void getUri() {
                    }

                    @Override // X.InterfaceC20079613ah
                    public final int LIZ() {
                        return bitRate2.isBytevc1();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final int getBitRate() {
                        return bitRate2.getBitRate();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final String getGearName() {
                        return bitRate2.getGearName();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final int getQualityType() {
                        return bitRate2.getQualityType();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final String LIZIZ() {
                        UrlModel urlModel = playAddr;
                        if (urlModel == null) {
                            return null;
                        }
                        return urlModel.getUri();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final int getHeight() {
                        UrlModel urlModel = playAddr;
                        if (urlModel != null) {
                            return urlModel.getHeight().intValue();
                        }
                        return 0;
                    }

                    @Override // X.InterfaceC20079613ah
                    public final String getKey() {
                        UrlModel urlModel = playAddr;
                        if (urlModel == null) {
                            return null;
                        }
                        return urlModel.getUrlKey();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final long getSize() {
                        UrlModel urlModel = playAddr;
                        if (urlModel == null) {
                            return 0L;
                        }
                        return urlModel.getSize();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final List<String> getUrls() {
                        UrlModel urlModel = playAddr;
                        if (urlModel == null) {
                            return Collections.emptyList();
                        }
                        return urlModel.getUrlList();
                    }

                    @Override // X.InterfaceC20079613ah
                    public final int getWidth() {
                        UrlModel urlModel = playAddr;
                        if (urlModel != null) {
                            return urlModel.getWidth().intValue();
                        }
                        return 0;
                    }
                });
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC20076613aD
    public final List<InterfaceC20079613ah> LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        if (this.a.getPlayAddrH264() != null) {
            arrayList.add(new C20057013Sz(this.a.getPlayAddrH264()));
        }
        if (this.a.getPlayAddrH265() != null) {
            arrayList.add(new C20057013Sz(this.a.getPlayAddrH265()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC20076613aD
    public final float getAspectRatio() {
        if (this.a.getWidth() != 0 && this.a.getHeight() != 0) {
            return (this.a.getWidth() * 1.0f) / this.a.getHeight();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC20076613aD
    public final String getKey() {
        String uri;
        String originUri;
        CommonHorizonUtils commonHorizonUtils = CommonHorizonUtils.INSTANCE;
        Aweme aweme = this.b;
        commonHorizonUtils.getClass();
        if (CommonHorizonUtils.LJ(aweme) && ClipLocalVideoKeyOpt.LIZ()) {
            VideoUrlModel playAddr = this.a.getPlayAddr();
            if (playAddr == null || (originUri = playAddr.getOriginUri()) == null) {
                return String.valueOf(C13TX.LIZ.nextInt(10000000));
            }
            return originUri;
        }
        VideoUrlModel playAddr2 = this.a.getPlayAddr();
        if (playAddr2 == null || (uri = playAddr2.getUri()) == null) {
            return String.valueOf(C13TX.LIZ.nextInt(10000000));
        }
        return uri;
    }

    public final void LJIIIZ(InterfaceC1685040tqF dPlayData) {
        Intrinsics.checkNotNullParameter(dPlayData, "dPlayData");
        dPlayData.LJJJZ();
        dPlayData.LJJIJL(((Boolean) HorizonVideoSRExperiment.LIZ.getValue()).booleanValue());
        dPlayData.LJJIFFI(this.c);
    }

    public C13TW(Video video, Aweme aweme, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(video, "video");
        this.a = video;
        this.b = aweme;
        this.c = map;
        C13ZW c13zw = new C13ZW();
        c13zw.LJJJI = true;
        c13zw.LJJIIJ = ((Boolean) HorizonVideoSRExperiment.LIZ.getValue()).booleanValue();
        this.d = c13zw;
    }
}
