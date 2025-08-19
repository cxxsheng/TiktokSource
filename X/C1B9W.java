package X;

import Y.ACallableS389S0100000_1;
import Y.ACallableS406S0100000_19;
import android.content.Context;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.experiment.ImageCropByTxtExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.HighValueArea;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1B9W, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1B9W extends AbsCard {
    public final Context d;
    public final boolean e;
    public int f;
    public final WeakHashMap<Aweme, C2204461B9l> g = new WeakHashMap<>();

    public void LIZLLL(Aweme aweme, LightenImageRequestBuilder builder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public String LJFF() {
        return null;
    }

    public String LJII() {
        return null;
    }

    public ImageDisplayListener LJIIIIZZ(C2ItemViewHolder c2ItemViewHolder, boolean z) {
        return null;
    }

    public boolean LJIIL() {
        return false;
    }

    public void LJIILIIL() {
    }

    public boolean LJIILJJIL() {
        return false;
    }

    public String LJIIZILJ() {
        return "-2";
    }

    public int LJIIJJI() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public int layoutId() {
        if (this.e) {
            return R.layout.__res_0x7f0d05f6;
        }
        return R.layout.__res_0x7f0d05f5;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public void onCardAdded() {
        int iLJ;
        C2FeedConfig c2FeedConfig;
        super.onCardAdded();
        int screenWidth = UIUtils.getScreenWidth(this.d);
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null && (c2FeedConfig = c2Feed.b) != null) {
            iLJ = ExtKt.LJ(c2FeedConfig.LJJIJIIJI);
        } else {
            iLJ = 0;
        }
        LJIJI((int) Math.floor((screenWidth - (iLJ * 3)) / 2.0f));
        Task.callInBackground(new ACallableS406S0100000_19(this, 47));
    }

    public void LJIJI(int i) {
        this.f = i;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1B9D;
    }

    public String LJIILL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = aweme.previewTitle;
        if (str == null) {
            return aweme.getDesc();
        }
        return str;
    }

    public String LJIILLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null) {
            return UserNameUtils.LIZIZ(author, "");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033 A[PHI: r1
      0x0033: PHI (r1v1 int) = (r1v0 int), (r1v7 int) binds: [B:19:0x0030, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float LJ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L2f
            int r1 = r0.getWidth()
        Lc:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L33
            int r0 = r0.getHeight()
        L16:
            float r2 = (float) r0
            float r0 = (float) r1
            float r2 = r2 / r0
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L22
            r1 = 1061158912(0x3f400000, float:0.75)
        L21:
            return r1
        L22:
            if (r0 == 0) goto L21
            r1 = 1068149419(0x3faaaaab, float:1.3333334)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L21
            r1 = 1070386381(0x3fcccccd, float:1.6)
            return r1
        L2f:
            r1 = 3
            if (r4 == 0) goto L33
            goto Lc
        L33:
            r0 = 4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B9W.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):float");
    }

    public C2226908hE LJI(Aweme aweme) {
        UrlModel avatarThumb;
        List<String> urlList;
        String uri;
        UrlModel avatarThumb2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null) {
            User author2 = aweme.getAuthor();
            if (author2 == null || (avatarThumb2 = author2.getAvatarThumb()) == null || (uri = avatarThumb2.getUri()) == null) {
                uri = "";
            }
            return new C2226908hE(uri, urlList);
        }
        return null;
    }

    public C2226908hE LJIIIZ(Aweme aweme) {
        UrlModel cover;
        List<String> urlList;
        String uri;
        UrlModel cover2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
            Video video2 = aweme.getVideo();
            if (video2 == null || (cover2 = video2.getCover()) == null || (uri = cover2.getUri()) == null) {
                uri = "";
            }
            return new C2226908hE(uri, urlList);
        }
        return null;
    }

    public String LJIIJ(Aweme aweme) {
        long diggCount;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = -1;
        }
        return StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(diggCount, "喜欢"), "w", "万", false, 4, (Object) null);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2CoverInfoListener
    public C2204461B9l getCoverCutInfo(Aweme aweme) {
        HighValueArea highValueArea;
        String aid;
        int iIntValue;
        Integer numValueOf;
        C2204461B9l c2204461B9l;
        UrlModel cover;
        Integer height;
        UrlModel cover2;
        Integer width;
        FallCardStruct fallCardStruct;
        if (aweme != null && (fallCardStruct = aweme.fallCardStruct) != null) {
            highValueArea = fallCardStruct.highValueArea;
        } else {
            highValueArea = null;
        }
        if (highValueArea != null && ((Boolean) ImageCropByTxtExp.LIZ.getValue()).booleanValue() && !LJIIL()) {
            if (this.g.get(aweme) == null) {
                int iLJ = (int) (LJ(aweme) * LJIIJJI());
                Video video = aweme.getVideo();
                int iIntValue2 = 0;
                if (video != null && (cover2 = video.getCover()) != null && (width = cover2.getWidth()) != null) {
                    iIntValue = width.intValue();
                } else {
                    iIntValue = 0;
                }
                Video video2 = aweme.getVideo();
                if (video2 != null && (cover = video2.getCover()) != null && (height = cover.getHeight()) != null) {
                    iIntValue2 = height.intValue();
                }
                WeakHashMap<Aweme, C2204461B9l> weakHashMap = this.g;
                int iLJIIJJI = LJIIJJI();
                long j = highValueArea.xMin;
                long j2 = highValueArea.yMin;
                weakHashMap.put(aweme, C2204451B9k.LIZIZ(iLJIIJJI, j, iLJ, j2, iIntValue, highValueArea.xMax - j, iIntValue2, highValueArea.yMax - j2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme id ");
                sb.append(aweme.getAid());
                sb.append(" txtArea ");
                sb.append(highValueArea);
                sb.append(" containerWidth ");
                sb.append(LJIIJJI());
                sb.append(" containerHeight ");
                sb.append(iLJ);
                sb.append(" sourceWidth ");
                sb.append(iIntValue);
                sb.append(" sourceHeight ");
                sb.append(iIntValue2);
                sb.append(" cutType ");
                C2204461B9l c2204461B9l2 = this.g.get(aweme);
                if (c2204461B9l2 != null) {
                    numValueOf = Integer.valueOf(c2204461B9l2.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                Context context = this.d;
                if (context != null && (c2204461B9l = this.g.get(aweme)) != null) {
                    c2204461B9l.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
                }
            }
            return this.g.get(aweme);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aweme id ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(" txtArea ");
        sb2.append(highValueArea);
        sb2.append(" exp open ");
        sb2.append(((Boolean) ImageCropByTxtExp.LIZ.getValue()).booleanValue());
        sb2.append(" resizeCover ");
        sb2.append(LJIIL());
        StringBuilderCache.release(sb2);
        return null;
    }

    public C1B9W(Context context, boolean z) {
        this.d = context;
        this.e = z;
        this.f = (int) Math.floor(UIUtils.getScreenWidth(context) / 2.0f);
    }

    public void LJIJ(Aweme aweme, DuxImageView duxImageView) {
        C2FeedConfig c2FeedConfig;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null && (c2FeedConfig = c2Feed.b) != null && c2FeedConfig.LJIIJJI) {
            if (aweme.isLike()) {
                if (duxImageView != null) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f082cfc);
                    DrawableCompat.setTint(duxImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView.getContext(), R.color.__res_0x7f060156));
                    return;
                }
                return;
            }
            if (duxImageView == null) {
                return;
            }
            duxImageView.setImageResource(R.drawable.__res_0x7f082d01);
            return;
        }
        if (aweme.isLike()) {
            if (duxImageView == null) {
                return;
            }
            duxImageView.setImageResource(R.drawable.__res_0x7f0813ae);
        } else {
            if (duxImageView == null) {
                return;
            }
            duxImageView.setImageResource(R.drawable.__res_0x7f0813b0);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        FragmentActivity fragmentActivity;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onClick(c2Model, holder);
        Context context = holder.itemView.getContext();
        Aweme aweme = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        }
        if (fragmentActivity == null || aweme == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
        } else {
            FeedC2RecommendServiceImpl.LIZ().c2EnterVideoDetail(fragmentActivity, aweme, holder.getView(R.id.cw__res_0x7f0a1738), -1L);
            Task.callInBackground(new ACallableS389S0100000_1(aweme, 14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b A[PHI: r11
      0x007b: PHI (r11v1 java.lang.Integer) = (r11v0 java.lang.Integer), (r11v5 java.lang.Integer) binds: [B:21:0x0076, B:23:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0188 A[PHI: r11
      0x0188: PHI (r11v4 java.lang.Integer) = (r11v1 java.lang.Integer), (r11v1 java.lang.Integer), (r11v5 java.lang.Integer) binds: [B:25:0x007f, B:27:0x008b, B:23:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r14, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B9W.onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }
}
