package X;

import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.TopicCardAppointStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoCoverStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2383509Fm implements InterfaceC2383809Fp, C0Y56, QModel {
    public final EntFeedItemType a;
    public Aweme b;
    public final TopicCardAppointStruct c;
    public final LogPbBean d;
    public C2384109Fs e;
    public C2384309Fu f;
    public int g;
    public C2383109Fi h;
    public Fragment i;
    public LifecycleOwner j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2383509Fm)) {
            return false;
        }
        C2383509Fm c2383509Fm = (C2383509Fm) obj;
        return this.a == c2383509Fm.a && Intrinsics.areEqual(this.b, c2383509Fm.b) && Intrinsics.areEqual(this.c, c2383509Fm.c) && Intrinsics.areEqual(this.d, c2383509Fm.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Aweme aweme = this.b;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        TopicCardAppointStruct topicCardAppointStruct = this.c;
        int iHashCode3 = (iHashCode2 + (topicCardAppointStruct == null ? 0 : topicCardAppointStruct.hashCode())) * 31;
        LogPbBean logPbBean = this.d;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendFeedAwemeModel(type=");
        sb.append(this.a);
        sb.append(", aweme=");
        sb.append(this.b);
        sb.append(", appointInfo=");
        sb.append(this.c);
        sb.append(", logPbBean=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1683600tnv() { // from class: X.0toH
            @Override // X.InterfaceC1684060tof
            public final Drawable LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LJ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final BlurOptions LJI() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                return C1683610tnw.LJ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final Float LIZJ() {
                return C1683610tnw.LIZ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final FakeHorizontalStruct LJFF() {
                return C1683610tnw.LIZJ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                return this.LIZ.LIZ();
            }

            @Override // X.InterfaceC1683600tnv
            public final Aweme getAweme() {
                return this.LIZ.b;
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return C1683610tnw.LIZLLL(this);
            }

            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                Video video;
                if (C2383609Fn.LIZ[this.LIZ.a.ordinal()] == 1) {
                    Aweme aweme = this.LIZ.b;
                    if (aweme != null && (video = aweme.getVideo()) != null) {
                        if (video.getWidth() >= video.getHeight()) {
                            return RenderType.FIT_INSIDE;
                        }
                        return RenderType.FIT_CROP;
                    }
                    return RenderType.FIT_INSIDE;
                }
                return RenderType.FIT_INSIDE;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                Float fValueOf;
                Video video;
                RenderType renderType;
                if (C2383609Fn.LIZ[this.LIZ.a.ordinal()] != 1) {
                    return null;
                }
                this.LIZ.getClass();
                if (AhaUtil.Companion.activity().LIZIZ() == null || (fValueOf = Float.valueOf((ScreenUtils.LIZ(r0) * 1.0f) - (((Number) RecommendFeedAwemeModelKt.LIZ.getValue()).intValue() * 2))) == null) {
                    return null;
                }
                Aweme aweme = this.LIZ.b;
                if (aweme != null) {
                    video = aweme.getVideo();
                } else {
                    video = null;
                }
                fValueOf.floatValue();
                float fFloatValue = fValueOf.floatValue() / 1.78f;
                if (video == null || video.getWidth() >= video.getHeight()) {
                    renderType = RenderType.FIT_INSIDE;
                } else {
                    renderType = RenderType.FIT_CROP;
                }
                if (C941510aV0.LIZ[renderType.ordinal()] != 1) {
                    return null;
                }
                return TuplesKt.to(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue));
            }
        };
    }

    public final String LIZIZ() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        int i = C2383409Fl.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2 || (aweme = this.b) == null || (seriesStructV2 = aweme.seriesInfo) == null) {
                return null;
            }
            return seriesStructV2.desc;
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null || (lVideoBriefStruct = aweme2.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null) {
            return null;
        }
        return albumInfoStruct.subTitle;
    }

    public final String LIZJ() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        SeriesStructV2 seriesStructV2;
        TopicCardAppointStruct topicCardAppointStruct;
        int i = C2383409Fl.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || (topicCardAppointStruct = this.c) == null) {
                    return null;
                }
                return topicCardAppointStruct.getTitle();
            }
            Aweme aweme = this.b;
            if (aweme == null || (seriesStructV2 = aweme.seriesInfo) == null) {
                return null;
            }
            return seriesStructV2.seriesName;
        }
        Aweme aweme2 = this.b;
        if (aweme2 == null || (lVideoBriefStruct = aweme2.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null) {
            return null;
        }
        return albumInfoStruct.title;
    }

    public final UrlModel LIZ() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        UrlModel urlModel;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        UrlModel horizontalCover;
        int i = C2383409Fl.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    TopicCardAppointStruct topicCardAppointStruct = this.c;
                    if (topicCardAppointStruct != null && (horizontalCover = topicCardAppointStruct.getHorizontalCover()) != null) {
                        return horizontalCover;
                    }
                    Aweme aweme = this.b;
                    if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
                        return albumInfoStruct2.cover;
                    }
                }
            } else {
                Aweme aweme2 = this.b;
                if (aweme2 != null) {
                    SeriesStructV2 seriesStructV2 = aweme2.seriesInfo;
                    if (seriesStructV2 != null && (urlModel = seriesStructV2.horizontalCoverUrl) != null) {
                        return urlModel;
                    }
                    SeriesStructV2 seriesStructV22 = aweme2.seriesInfo;
                    if (seriesStructV22 != null) {
                        return seriesStructV22.coverUrl;
                    }
                }
            }
        } else {
            Aweme aweme3 = this.b;
            if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                return albumInfoStruct.cover;
            }
        }
        return null;
    }

    public final UrlModel LIZLLL() {
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<LVideoCoverStruct> list;
        Object next;
        SeriesStructV2 seriesStructV2;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        List<LVideoCoverStruct> list2;
        Object next2;
        UrlModel verticalCover;
        int i = C2383409Fl.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    TopicCardAppointStruct topicCardAppointStruct = this.c;
                    if (topicCardAppointStruct != null && (verticalCover = topicCardAppointStruct.getVerticalCover()) != null) {
                        return verticalCover;
                    }
                    Aweme aweme = this.b;
                    if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null && (list2 = albumInfoStruct2.coverList) != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (((LVideoCoverStruct) next2).style == 2) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        LVideoCoverStruct lVideoCoverStruct = (LVideoCoverStruct) next2;
                        if (lVideoCoverStruct != null) {
                            return lVideoCoverStruct.cover;
                        }
                    }
                }
            } else {
                Aweme aweme2 = this.b;
                if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null) {
                    return seriesStructV2.coverUrl;
                }
            }
        } else {
            Aweme aweme3 = this.b;
            if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list = albumInfoStruct.coverList) != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((LVideoCoverStruct) next).style == 2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LVideoCoverStruct lVideoCoverStruct2 = (LVideoCoverStruct) next;
                if (lVideoCoverStruct2 != null) {
                    return lVideoCoverStruct2.cover;
                }
            }
        }
        return null;
    }

    public C2383509Fm(EntFeedItemType type, Aweme aweme, TopicCardAppointStruct topicCardAppointStruct, LogPbBean logPbBean) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        this.b = aweme;
        this.c = topicCardAppointStruct;
        this.d = logPbBean;
        this.e = new C2384109Fs(0);
        this.f = new C2384309Fu(0);
        this.g = -1;
    }

    public /* synthetic */ C2383509Fm(EntFeedItemType entFeedItemType, Aweme aweme, TopicCardAppointStruct topicCardAppointStruct, LogPbBean logPbBean, int i) {
        this(entFeedItemType, (i & 2) != 0 ? null : aweme, (i & 4) != 0 ? null : topicCardAppointStruct, (i & 8) != 0 ? null : logPbBean);
    }
}
