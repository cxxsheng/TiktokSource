package X;

import X.C039F;
import X.C0XNL;
import X.C792870Uwk;
import X.C809480ViR;
import X.C809490ViS;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ImageSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ViR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809480ViR extends RecyclerView.Adapter<C787710UoQ> {
    public final FeedVideoAbstractSectionPresenter a;
    public final List<VideoAbstractSections> b;
    public Aweme c;
    public VideoItemParams d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C809480ViR(FeedVideoAbstractSectionPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.b = new ArrayList();
    }

    public final void LLLLIL(List<VideoAbstractSections> list) {
        ((ArrayList) this.b).clear();
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.b).addAll(list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C787710UoQ holder = (C787710UoQ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.a.B.removeObserver(holder.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        Fragment fragment;
        C787710UoQ holder = (C787710UoQ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            this.a.B.observe(fragment, holder.i);
        }
        holder.h2(this.a.B.getValue());
        holder.d.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        boolean z = false;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d09db, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C787710UoQ c787710UoQ = new C787710UoQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c787710UoQ.f = this.c;
        c787710UoQ.j = this.a.z;
        if (getItemCount() == 1) {
            z = true;
        }
        c787710UoQ.f2322m = z;
        c787710UoQ.e = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.VideoAbstractSectionAdapter$onCreateViewHolder$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, VideoAbstractSectionAdapter$onCreateViewHolder$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(VideoAbstractSectionAdapter$onCreateViewHolder$1$1 videoAbstractSectionAdapter$onCreateViewHolder$1$1, View view) {
                String simpleName;
                NextLiveData<Boolean> nextLiveData;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext;
                if (c787710UoQ.l != -1.0f) {
                    ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 474);
                    if (c787710UoQ.k < 0) {
                        aLambdaS850S0100000_19.invoke();
                    } else {
                        VideoItemParams videoItemParams = this.d;
                        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                            C809480ViR c809480ViR = this;
                            feedPlayerContext.seek(c809480ViR.c, c787710UoQ.l);
                            feedPlayerContext.LJJIL(c809480ViR.c);
                        }
                        C809490ViS c809490ViS = (C809490ViS) this.a.u.getValue();
                        if (c809490ViS != null && (nextLiveData = c809490ViS.a) != null) {
                            nextLiveData.setValue(Boolean.TRUE);
                        }
                        C039F.LIZJ(c787710UoQ.f);
                        DmtToast dmtToast = this.a.f10058t;
                        if (dmtToast != null) {
                            dmtToast.cancel();
                        }
                        FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter = this.a;
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getResources().getText(R.string.__res_0x7f111c79));
                        sb.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) c787710UoQ.k), false));
                        feedVideoAbstractSectionPresenter.f10058t = DmtToast.makeNeutralToast(applicationContext, StringBuilderCache.release(sb));
                        DmtToast dmtToast2 = this.a.f10058t;
                        if (dmtToast2 != null) {
                            dmtToast2.show();
                        }
                        this.a.LJJJJLL("time_jump");
                        aLambdaS850S0100000_19.invoke();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(videoAbstractSectionAdapter$onCreateViewHolder$1$1.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.videoabstract.VideoAbstractSectionAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_feed_quick_presenter_videoabstract_VideoAbstractSectionAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        return c787710UoQ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iRoundToInt;
        String strLIZ;
        int i2;
        int iRoundToInt2;
        int iRoundToInt3;
        Video video;
        int duration;
        C787710UoQ holder = (C787710UoQ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.g = i;
        VideoAbstractSections videoAbstractSections = (VideoAbstractSections) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        ViewGroup.LayoutParams layoutParams = holder.d.getLayoutParams();
        int screenWidth = UIUtils.getScreenWidth(holder.a.getContext());
        if (holder.f2322m) {
            iRoundToInt = screenWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 106, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 217, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.width = iRoundToInt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.d, layoutParams);
        holder.itemView.setVisibility(8);
        holder.l = -1.0f;
        if (videoAbstractSections != null) {
            Aweme aweme = holder.f;
            if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0 && videoAbstractSections.getJumpTime() < duration) {
                holder.l = (videoAbstractSections.getJumpTime() * 100.0f) / duration;
                holder.k = videoAbstractSections.getJumpTime();
            }
            holder.itemView.setVisibility(0);
            holder.b.setVisibility(8);
            String strRelease = "";
            if (videoAbstractSections.getJumpTime() < 0) {
                strLIZ = "";
            } else {
                strLIZ = C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstractSections.getJumpTime()), false);
            }
            String title = videoAbstractSections.getTitle();
            String contentText = videoAbstractSections.getContentText();
            if (title != null && title.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(StringsKt__StringsJVMKt.replace$default(title, "\n", " ", false, 4, (Object) null));
                strRelease = StringBuilderCache.release(sb);
                if (contentText != null && contentText.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append((char) 65292);
                    sb2.append(StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null));
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else if (contentText != null && contentText.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append(StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null));
                strRelease = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strLIZ);
            sb4.append(' ');
            sb4.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb4);
            holder.a.setLines(holder.j);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
            if (videoAbstractSections.getJumpTime() >= 0) {
                i2 = 14;
            } else {
                i2 = 0;
            }
            spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0), 0, 1, 33);
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, strLIZ.length(), 33);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(0);
            Rect rect = new Rect();
            rect.top = 0;
            rect.left = 0;
            rect.bottom = 0;
            if (videoAbstractSections.getJumpTime() >= 0) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt2 = 0;
            }
            rect.right = iRoundToInt2;
            shapeDrawable.setBounds(rect);
            spannableStringBuilder.setSpan(new ImageSpan(shapeDrawable), strLIZ.length(), strLIZ.length() + 1, 33);
            if (holder.f2322m) {
                iRoundToInt3 = UIUtils.getScreenWidth(holder.a.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 125, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 197, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            TextView textView = holder.a;
            TextPaint paint = textView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, paint, iRoundToInt3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (staticLayout.getLineCount() > holder.j) {
                float fMeasureText = paint.measureText("...") + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(staticLayout.getLineStart(0), staticLayout.getLineEnd(0));
                int lineStart = staticLayout.getLineStart(1);
                CharSequence charSequenceSubSequence2 = spannableStringBuilder.subSequence(lineStart, paint.breakText(spannableStringBuilder, lineStart, staticLayout.getLineEnd(1), true, iRoundToInt3 - fMeasureText, null) + lineStart);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(charSequenceSubSequence2);
                spannableStringBuilder2.append((CharSequence) "...");
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(charSequenceSubSequence);
                spannableStringBuilder.append('\n');
                spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                holder.b.setVisibility(0);
                C1214150hak.LJI(holder.b, (int) (paint.measureText(spannableStringBuilder2, 0, spannableStringBuilder2.length()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            textView.setText(spannableStringBuilder);
            if (holder.k >= 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d3);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(holder.c);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
                lightenImageRequestBuilderLoad.display();
                Paint.FontMetrics fontMetrics = holder.a.getPaint().getFontMetrics();
                C1214150hak.LJIIIIZZ(holder.c, (int) (((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (((fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading) / 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.d, holder.e);
        }
    }
}
