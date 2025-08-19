package X;

import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimPlayTokenAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325440kUF {
    public static final InterfaceC20076613aD LIZ(final Aweme aweme, final String subtag) {
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        if (aweme != null && aweme.getVideo() != null) {
            final Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            final C13ZW c13zw = new C13ZW();
            return new InterfaceC20076613aD() { // from class: X.13St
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
                public final String getSubTag() {
                    return subtag;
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
                    final Video video2 = video;
                    Intrinsics.checkNotNullParameter(video2, "video");
                    return new InterfaceC20084013bP() { // from class: X.13Sk
                        @Override // X.InterfaceC20084013bP
                        public final List<JsonElement> LIZ() {
                            return video2.getVideoThumbs();
                        }

                        @Override // X.InterfaceC20084013bP
                        public final SimDashVideoInfo LIZIZ() {
                            return C20055313Si.LIZ(video2.getDashVideoInfo());
                        }

                        @Override // X.InterfaceC20084013bP
                        public final SimPlayTokenAuth LIZJ() {
                            return C20055213Sh.LJII(video2.getDrmTokenAuth());
                        }
                    };
                }

                @Override // X.InterfaceC20076613aD
                public final List<InterfaceC20079613ah> LJI() {
                    ArrayList arrayList = new ArrayList();
                    List<BitRate> bitRate = video.getBitRate();
                    if (bitRate != null) {
                        Aweme aweme2 = aweme;
                        for (final BitRate bitRate2 : bitRate) {
                            Intrinsics.checkNotNull(bitRate2);
                            Intrinsics.checkNotNullParameter(aweme2, "aweme");
                            Intrinsics.checkNotNullParameter(bitRate2, "bitRate");
                            final UrlModel playAddr = bitRate2.getPlayAddr();
                            arrayList.add(new InterfaceC20079613ah() { // from class: X.13Su
                                @Override // X.InterfaceC20079613ah
                                public final /* synthetic */ int getHeight() {
                                    return 0;
                                }

                                @Override // X.InterfaceC20079613ah
                                public final /* synthetic */ void getUri() {
                                }

                                @Override // X.InterfaceC20079613ah
                                public final /* synthetic */ int getWidth() {
                                    return 0;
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
                                public final int LIZ() {
                                    if (bitRate2.isBytevc1() == 1) {
                                        return 1;
                                    }
                                    return 0;
                                }

                                @Override // X.InterfaceC20079613ah
                                public final String LIZIZ() {
                                    UrlModel urlModel = playAddr;
                                    if (urlModel != null) {
                                        return urlModel.getUri();
                                    }
                                    return null;
                                }

                                @Override // X.InterfaceC20079613ah
                                public final String getKey() {
                                    UrlModel urlModel = playAddr;
                                    if (urlModel != null) {
                                        return urlModel.getUrlKey();
                                    }
                                    return null;
                                }

                                @Override // X.InterfaceC20079613ah
                                public final long getSize() {
                                    UrlModel urlModel = playAddr;
                                    if (urlModel != null) {
                                        return urlModel.getSize();
                                    }
                                    return 0L;
                                }

                                @Override // X.InterfaceC20079613ah
                                public final List<String> getUrls() {
                                    UrlModel urlModel = playAddr;
                                    if (urlModel == null) {
                                        return CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    return C0G0D.LIZIZ(urlModel.getUrlList());
                                }
                            });
                        }
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC20076613aD
                public final List<InterfaceC20079613ah> LJIIIIZZ() {
                    ArrayList arrayList = new ArrayList();
                    final VideoUrlModel playAddrH264 = video.getPlayAddrH264();
                    if (playAddrH264 != null) {
                        arrayList.add(new InterfaceC20079613ah() { // from class: X.13Ss
                            @Override // X.InterfaceC20079613ah
                            public final int getBitRate() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ String getGearName() {
                                return "";
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getHeight() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getQualityType() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ void getUri() {
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getWidth() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final int LIZ() {
                                return playAddrH264.isH265() ? 1 : 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String LIZIZ() {
                                return playAddrH264.getOriginUri();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String getKey() {
                                return playAddrH264.getUrlKey();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final long getSize() {
                                return playAddrH264.getSize();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final List<String> getUrls() {
                                return playAddrH264.getUrlList();
                            }
                        });
                    }
                    final VideoUrlModel playAddrH265 = video.getPlayAddrH265();
                    if (playAddrH265 != null) {
                        arrayList.add(new InterfaceC20079613ah() { // from class: X.13Ss
                            @Override // X.InterfaceC20079613ah
                            public final int getBitRate() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ String getGearName() {
                                return "";
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getHeight() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getQualityType() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ void getUri() {
                            }

                            @Override // X.InterfaceC20079613ah
                            public final /* synthetic */ int getWidth() {
                                return 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final int LIZ() {
                                return playAddrH265.isH265() ? 1 : 0;
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String LIZIZ() {
                                return playAddrH265.getOriginUri();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final String getKey() {
                                return playAddrH265.getUrlKey();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final long getSize() {
                                return playAddrH265.getSize();
                            }

                            @Override // X.InterfaceC20079613ah
                            public final List<String> getUrls() {
                                return playAddrH265.getUrlList();
                            }
                        });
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
        }
        return new InterfaceC20076613aD() { // from class: X.0kUG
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
            public final /* synthetic */ InterfaceC20084013bP getVideoModel() {
                return null;
            }

            @Override // X.InterfaceC20076613aD
            public final String getSubTag() {
                return subtag;
            }

            @Override // X.InterfaceC20076613aD
            public final List<InterfaceC20079613ah> LJIIIIZZ() {
                return new ArrayList();
            }
        };
    }
}
