package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.13as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080713as implements InterfaceC20099313ds {
    public final /* synthetic */ Aweme LIZ;
    public final /* synthetic */ C13ZW LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13aY] */
    public final C20078713aY LIZ() {
        final InterfaceC20076613aD interfaceC20076613aD;
        final Aweme aweme = this.LIZ;
        if (aweme != null && aweme.getVideo() != null) {
            final Video video = aweme.getVideo();
            interfaceC20076613aD = new InterfaceC20076613aD() { // from class: X.13Sy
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
                public final C13ZW LJ() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ HashMap LJFF() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String LJII() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String getAwemeId() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String getSubTag() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final long LIZJ() {
                    return video.cdnUrlExpired;
                }

                @Override // X.InterfaceC20076613aD
                public final long getDuration() {
                    return video.getDuration();
                }

                @Override // X.InterfaceC20076613aD
                public final String getKey() {
                    return aweme.getAid();
                }

                @Override // X.InterfaceC20076613aD
                public final String getRatio() {
                    return video.getRatio();
                }

                @Override // X.InterfaceC20076613aD
                public final InterfaceC20084013bP getVideoModel() {
                    return new C20055613Sl(video);
                }

                @Override // X.InterfaceC20076613aD
                public final List<InterfaceC20079613ah> LJI() {
                    ArrayList arrayList = new ArrayList();
                    List<BitRate> bitRate = video.getBitRate();
                    if (bitRate != null && bitRate.size() != 0) {
                        for (final BitRate bitRate2 : bitRate) {
                            final UrlModel playAddr = bitRate2.getPlayAddr();
                            arrayList.add(new InterfaceC20079613ah() { // from class: X.13Sx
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
                    if (video.getPlayAddrH264() != null) {
                        arrayList.add(new C20057013Sz(video.getPlayAddrH264()));
                    }
                    if (video.getPlayAddrH265() != null) {
                        arrayList.add(new C20057013Sz(video.getPlayAddrH265()));
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC20076613aD
                public final float getAspectRatio() {
                    if (video.getWidth() != 0 && video.getHeight() != 0) {
                        return (video.getWidth() * 1.0f) / video.getHeight();
                    }
                    return 0.0f;
                }
            };
        } else {
            interfaceC20076613aD = new InterfaceC20076613aD() { // from class: X.0kUH
                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ List LIZ() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ long LIZJ() {
                    return 0L;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ void LIZLLL() {
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ C13ZW LJ() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ HashMap LJFF() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ List LJI() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String LJII() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ float getAspectRatio() {
                    return 0.0f;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String getAwemeId() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final long getDuration() {
                    return 0L;
                }

                @Override // X.InterfaceC20076613aD
                public final String getKey() {
                    return "emptyKey";
                }

                @Override // X.InterfaceC20076613aD
                public final String getRatio() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ String getSubTag() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final /* synthetic */ InterfaceC20084013bP getVideoModel() {
                    return null;
                }

                @Override // X.InterfaceC20076613aD
                public final List<InterfaceC20079613ah> LJIIIIZZ() {
                    return new ArrayList();
                }
            };
        }
        final C13ZW c13zw = this.LIZIZ;
        return new InterfaceC20076613aD() { // from class: X.13aY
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
            public final /* synthetic */ HashMap LJFF() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ String LJII() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final /* synthetic */ String getAwemeId() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final C13ZW LJ() {
                return c13zw;
            }

            @Override // X.InterfaceC20076613aD
            public final long LIZJ() {
                return interfaceC20076613aD.LIZJ();
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJI() {
                return interfaceC20076613aD.LJI();
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJIIIIZZ() {
                return interfaceC20076613aD.LJIIIIZZ();
            }

            @Override // X.InterfaceC20076613aD
            public final float getAspectRatio() {
                return interfaceC20076613aD.getAspectRatio();
            }

            @Override // X.InterfaceC20076613aD
            public final long getDuration() {
                return interfaceC20076613aD.getDuration();
            }

            @Override // X.InterfaceC20076613aD
            public final String getKey() {
                return interfaceC20076613aD.getKey();
            }

            @Override // X.InterfaceC20076613aD
            public final String getRatio() {
                return interfaceC20076613aD.getRatio();
            }

            @Override // X.InterfaceC20076613aD
            public final String getSubTag() {
                return interfaceC20076613aD.getSubTag();
            }

            @Override // X.InterfaceC20076613aD
            public final InterfaceC20084013bP getVideoModel() {
                return interfaceC20076613aD.getVideoModel();
            }
        };
    }

    public C20080713as(Aweme aweme, C13ZW c13zw) {
        this.LIZ = aweme;
        this.LIZIZ = c13zw;
    }
}
