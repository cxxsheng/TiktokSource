package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS246S0000000_1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.FollowTopAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamCutPosition;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.commerce.base.view.ILayoutParamsEnv;
import com.bytedance.commerce.base.view.MarginLayoutParamsEnv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.settings.FollowSkylightAvatarSizeOptExp;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.FollowLiveSkyLightVHPlayManager;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.SkyLightLiveAnimHelper;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.template.SkyLightCenterView;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SkylightLiveCircleView;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202436142t extends AbstractC202437142u implements C143N, AnonymousClass1430, C142I, C143A {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C141R<Object> f4130m;
    public boolean n;
    public final SkyLightCenterView o;
    public final boolean p;
    public final Lazy q;

    @Override // X.C143A
    public final boolean isPlaying() {
        return p2().g;
    }

    public final FollowLiveSkyLightVHPlayManager p2() {
        return (FollowLiveSkyLightVHPlayManager) this.q.getValue();
    }

    @Override // X.AnonymousClass1430
    public final void LJJJLIIL() {
        if (this.n) {
            Set<C143N> set = SkyLightLiveAnimHelper.LIZ;
            Set<C143N> set2 = SkyLightLiveAnimHelper.LIZ;
            set2.remove(this);
            if (set2.isEmpty()) {
                SkyLightLiveAnimHelper.LIZ().cancel();
                SkyLightLiveAnimHelper.LIZIZ = false;
            }
        }
    }

    @Override // X.C143A
    public final void hide() {
        SkyLightCenterView skyLightCenterView;
        RadiusLayout previewContainer;
        FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManagerP2 = p2();
        if (followLiveSkyLightVHPlayManagerP2.e == 1 && (skyLightCenterView = followLiveSkyLightVHPlayManagerP2.b) != null && (previewContainer = skyLightCenterView.getPreviewContainer()) != null) {
            previewContainer.setVisibility(8);
        }
    }

    @Override // X.AbstractC202437142u
    public final C142A i2() {
        C142A c142aI2 = super.i2();
        c142aI2.LIZIZ = j2();
        C141R<Object> c141r = this.f4130m;
        if (c141r != null) {
            c141r.LJ(c142aI2, this.c);
        }
        return c142aI2;
    }

    @Override // X.AnonymousClass1430
    public final boolean isAnimating() {
        Set<C143N> set = SkyLightLiveAnimHelper.LIZ;
        Intrinsics.checkNotNullParameter(this, "callback");
        if (SkyLightLiveAnimHelper.LIZ.contains(this) && SkyLightLiveAnimHelper.LIZ().isRunning()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC202437142u
    public final void onViewRecycled() {
        InterfaceC19498211Ab interfaceC19498211Ab;
        FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManagerP2 = p2();
        followLiveSkyLightVHPlayManagerP2.g = false;
        if (followLiveSkyLightVHPlayManagerP2.e == 1 && (interfaceC19498211Ab = (InterfaceC19498211Ab) followLiveSkyLightVHPlayManagerP2.d.getValue()) != null) {
            interfaceC19498211Ab.unbind();
        }
    }

    @Override // X.C143A
    public final void show() {
        SkyLightCenterView skyLightCenterView;
        RadiusLayout previewContainer;
        FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManagerP2 = p2();
        if (followLiveSkyLightVHPlayManagerP2.e == 1 && (skyLightCenterView = followLiveSkyLightVHPlayManagerP2.b) != null && (previewContainer = skyLightCenterView.getPreviewContainer()) != null) {
            previewContainer.setVisibility(0);
        }
    }

    @Override // X.AnonymousClass1430
    public final void startAnimation() {
        if (!isPlaying() && this.n) {
            Set<C143N> set = SkyLightLiveAnimHelper.LIZ;
            SkyLightLiveAnimHelper.LIZ.add(this);
            SkyLightLiveAnimHelper.LIZIZ();
        }
    }

    @Override // X.C143A
    public final void stopPlay() {
        InterfaceC19498211Ab interfaceC19498211Ab;
        FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManagerP2 = p2();
        if (followLiveSkyLightVHPlayManagerP2.e == 1 && (interfaceC19498211Ab = (InterfaceC19498211Ab) followLiveSkyLightVHPlayManagerP2.d.getValue()) != null) {
            interfaceC19498211Ab.stopPlay();
        }
        followLiveSkyLightVHPlayManagerP2.g = false;
        startAnimation();
    }

    public final Pair<Integer, Integer> o2() {
        SkyLightCenterView skyLightCenterView = this.o;
        if (skyLightCenterView != null) {
            int primaryCoverViewWidth = 0;
            int primaryCoverViewLeft = skyLightCenterView.getPrimaryCoverViewLeft();
            SkyLightCenterView skyLightCenterView2 = this.o;
            if (skyLightCenterView2 != null) {
                primaryCoverViewWidth = skyLightCenterView2.getPrimaryCoverViewWidth();
            }
            return new Pair<>(Integer.valueOf(primaryCoverViewLeft), Integer.valueOf(primaryCoverViewWidth));
        }
        return new Pair<>(Integer.valueOf(this.j.getLeft()), Integer.valueOf(this.j.getMeasuredWidth()));
    }

    @Override // X.C143A
    public final void LIZLLL() {
        FrameLayout primaryCoverMask;
        SkylightLiveCircleView borderCircle;
        InterfaceC19498211Ab interfaceC19498211Ab;
        FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManagerP2 = p2();
        if (followLiveSkyLightVHPlayManagerP2.e == 1 && (interfaceC19498211Ab = (InterfaceC19498211Ab) followLiveSkyLightVHPlayManagerP2.d.getValue()) != null) {
            interfaceC19498211Ab.LIZJ(null, false);
        }
        followLiveSkyLightVHPlayManagerP2.g = true;
        LJJJLIIL();
        SkyLightCenterView skyLightCenterView = this.o;
        if (skyLightCenterView != null && (borderCircle = skyLightCenterView.getBorderCircle()) != null) {
            borderCircle.setFraction(0.0f);
        }
        SkyLightCenterView skyLightCenterView2 = this.o;
        CircleImageView primaryCoverView = null;
        if (skyLightCenterView2 != null) {
            primaryCoverView = skyLightCenterView2.getPrimaryCoverView();
        }
        if (primaryCoverView != null) {
            primaryCoverView.setScaleX(1.0f);
            primaryCoverView.setScaleY(1.0f);
        }
        SkyLightCenterView skyLightCenterView3 = this.o;
        if (skyLightCenterView3 != null && (primaryCoverMask = skyLightCenterView3.getPrimaryCoverMask()) != null) {
            primaryCoverMask.setScaleX(1.0f);
            primaryCoverMask.setScaleY(1.0f);
        }
    }

    @Override // X.AbstractC202437142u
    public final void LLJLL() {
        int measuredWidth;
        List arrayList;
        CircleImageView primaryCoverView;
        CircleImageView primaryCoverView2;
        C141Y c141y = this.c;
        C141R<Object> c141r = this.f4130m;
        if (c141r != null && c141y != null) {
            C202424142h c202424142h = new C202424142h();
            c202424142h.LIZ = this.itemView;
            c202424142h.LIZJ = this.d;
            c202424142h.LIZLLL = j2();
            c202424142h.LJ = this.l;
            c202424142h.LJFF = this.f;
            Rect rect = c202424142h.LIZIZ;
            int measuredHeight = 0;
            int[] intArray = ArraysKt___ArraysKt.toIntArray(new Integer[]{0, 0});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.itemView, intArray);
            int i = intArray[0];
            rect.left = i;
            rect.top = intArray[1];
            SkyLightCenterView skyLightCenterView = this.o;
            if (skyLightCenterView != null && (primaryCoverView2 = skyLightCenterView.getPrimaryCoverView()) != null) {
                measuredWidth = primaryCoverView2.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            rect.right = i + measuredWidth;
            int i2 = intArray[1];
            SkyLightCenterView skyLightCenterView2 = this.o;
            if (skyLightCenterView2 != null && (primaryCoverView = skyLightCenterView2.getPrimaryCoverView()) != null) {
                measuredHeight = primaryCoverView.getMeasuredHeight();
            }
            rect.bottom = i2 + measuredHeight;
            c141r.LJIIZILJ(c141y, c202424142h);
            C142A c142aI2 = i2();
            int i3 = c142aI2.LIZ;
            int i4 = c142aI2.LIZIZ;
            String str = c142aI2.LIZJ;
            long j = c142aI2.LIZLLL;
            String str2 = c142aI2.LJ;
            Boolean bool = c142aI2.LJFF;
            boolean z = c142aI2.LJI;
            String str3 = c142aI2.LJII;
            String str4 = c142aI2.LJIIIIZZ;
            Map<String, Object> map = c142aI2.LJIIJ;
            Context context = this.b;
            if (context instanceof FragmentActivity) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                arrayList = C2255108lm.LIZ((FragmentActivity) context).o;
            } else {
                arrayList = new ArrayList();
            }
            SkyLightLogger.LIZIZ(i3, i4, str, j, str2, bool, z, str3, str4, map, arrayList.size(), c142aI2.LJIIIZ);
        }
    }

    @Override // X.AbstractC202437142u
    public final void l2() {
        C939740aS9 c939740aS9;
        String strLIZIZ;
        long roomId;
        C939740aS9 c939740aS92;
        Room roomLIZJ;
        C939740aS9 c939740aS93;
        if (this.f4130m != null) {
            C141Y c141y = this.c;
            if (c141y != null && (c939740aS9 = c141y.LIZIZ) != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c0958.d15873_i");
                sb.append(j2() + 1);
                String strRelease = StringBuilderCache.release(sb);
                PageFinder pageFinderVia = PageFinder.via(btmSDK.getCurrentResumedPage());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                BcmParams bcmParams = new BcmParams();
                C141Y c141y2 = this.c;
                if (c141y2 != null && (c939740aS93 = c141y2.LIZIZ) != null) {
                    strLIZIZ = c939740aS93.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                bcmParams.put("request_id", strLIZIZ);
                C141Y c141y3 = this.c;
                if (c141y3 != null && (c939740aS92 = c141y3.LIZIZ) != null && (roomLIZJ = c939740aS92.LIZJ()) != null) {
                    roomId = roomLIZJ.getRoomId();
                } else {
                    roomId = -1;
                }
                bcmParams.put("room_id", roomId);
                String strValueOf = String.valueOf(btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, bcmParams));
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c939740aS9.LJIIL = strValueOf;
            }
            C141R<Object> c141r = this.f4130m;
            C141Y c141y4 = this.c;
            C202424142h c202424142h = new C202424142h();
            c202424142h.LIZJ = this.d;
            c202424142h.LIZLLL = j2();
            c141r.LJIILJJIL(c141y4, c202424142h, i2());
        }
        super.l2();
    }

    /* JADX WARN: Type inference failed for: r0v115, types: [T, kotlin.Unit] */
    @Override // X.AbstractC202437142u
    public final void h2() throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C142F c142fLJFF;
        boolean z;
        String str;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C141Y c141y;
        C939740aS9 c939740aS9;
        Room roomLIZJ;
        StreamCutPosition streamCutPosition;
        FollowTopAppearance followTopAppearance;
        InterfaceC19498211Ab interfaceC19498211Ab;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        C142E c142e;
        C142E c142e2;
        final C142H c142h;
        RadiusLayout previewContainer;
        C202428142l c202428142l;
        final C142E c142e3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        int i3;
        C142E c142e4;
        CircleImageView primaryCoverView;
        CircleImageView primaryCoverView2;
        C142C c142c;
        C141R<Object> c141r = this.f4130m;
        final C142C c142c2 = null;
        if (c141r != null) {
            c142fLJFF = c141r.LJFF(this.c, this.l);
        } else {
            c142fLJFF = null;
        }
        int iLJIJI = 0;
        if (c142fLJFF != null) {
            z = c142fLJFF.LJFF;
        } else {
            z = false;
        }
        this.n = z;
        if (c142fLJFF != null && (c142c = c142fLJFF.LIZIZ) != null) {
            c142c.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#121212");
        }
        if (c142fLJFF != null && (c142e4 = c142fLJFF.LIZ) != null && c142e4.LIZLLL) {
            SkyLightCenterView skyLightCenterView = this.o;
            if (skyLightCenterView != null && (primaryCoverView2 = skyLightCenterView.getPrimaryCoverView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(primaryCoverView2, new ACListenerS40S0100000_2(this, 2128));
            }
            SkyLightCenterView skyLightCenterView2 = this.o;
            if (skyLightCenterView2 != null && (primaryCoverView = skyLightCenterView2.getPrimaryCoverView()) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(primaryCoverView, new ATListenerS246S0000000_1(2));
            }
        }
        final SkyLightCenterView skyLightCenterView3 = this.o;
        int i4 = 4;
        if (skyLightCenterView3 != null && c142fLJFF != null && (c142e3 = c142fLJFF.LIZ) != null) {
            if (!((ArrayList) c142e3.LIZ).isEmpty()) {
                GenericDraweeHierarchy hierarchy = skyLightCenterView3.c.getHierarchy();
                Context context = skyLightCenterView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                hierarchy.setPlaceholderImage(C847820X7p.LIZLLL(context, R.drawable.__res_0x7f081861));
                FrescoHelper.LIZIZ(skyLightCenterView3.c, (AppImageUri) ((ArrayList) c142e3.LIZ).get(0), "follow_user_skylight_avatar");
                skyLightCenterView3.c.setColorFilter((ColorFilter) null);
                Integer num = c142e3.LIZIZ;
                if (num != null) {
                    skyLightCenterView3.e.LIZJ(num.intValue(), num.intValue());
                }
                SkylightLiveCircleView skylightLiveCircleView = skyLightCenterView3.e;
                if (c142e3.LIZJ) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                skylightLiveCircleView.setVisibility(i3);
                Integer numValueOf = Integer.valueOf(c142e3.LJIIIIZZ);
                if (numValueOf.intValue() != -1) {
                    int iIntValue = numValueOf.intValue();
                    skyLightCenterView3.c.setPadding(iIntValue, iIntValue, iIntValue, iIntValue);
                }
            }
            skyLightCenterView3.c.setBackgroundResource(skyLightCenterView3.k);
            if (((ArrayList) c142e3.LIZ).size() > 1 && c142e3.LJ) {
                FrescoHelper.LIZIZ(skyLightCenterView3.f, (AppImageUri) ((ArrayList) c142e3.LIZ).get(1), "follow_user_skylight_avatar");
                skyLightCenterView3.f.setVisibility(0);
                skyLightCenterView3.g.setVisibility(0);
                if (C217600lv.LIZ && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) skyLightCenterView3.l.getLayoutParams()) != null) {
                    marginLayoutParams4.rightMargin = (int) UIUtils.dip2Px(skyLightCenterView3.getContext(), 0.0f);
                }
            } else {
                skyLightCenterView3.f.setVisibility(8);
                skyLightCenterView3.g.setVisibility(8);
                if (C217600lv.LIZ && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) skyLightCenterView3.l.getLayoutParams()) != null) {
                    marginLayoutParams3.rightMargin = (int) UIUtils.dip2Px(skyLightCenterView3.getContext(), 3.0f);
                }
            }
            ImageView imageView = skyLightCenterView3.h;
            if (c142e3.LJFF) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            DuxCircleImageView duxCircleImageView = skyLightCenterView3.l;
            if (c142e3.LJII) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            duxCircleImageView.setVisibility(i2);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            C0HHR.LJ(skyLightCenterView3.c, new C0T9N() { // from class: X.142x
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    CharSequence charSequence;
                    C142H c142h2 = c142e3.LJI;
                    CharSequence charSequenceRelease = null;
                    if (c142h2 != null && c142h2.LIZ != null) {
                        if (c142h2 != null) {
                            charSequence = c142h2.LIZ;
                        } else {
                            charSequence = null;
                        }
                        accessibilityNodeInfoCompat.setClassName(charSequence);
                    }
                    C142H c142h3 = c142e3.LJI;
                    if (c142h3 != null && c142h3.LIZIZ != null) {
                        if (skyLightCenterView3.l.getVisibility() == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            C142H c142h4 = c142e3.LJI;
                            if (c142h4 != null) {
                                charSequenceRelease = c142h4.LIZIZ;
                            }
                            sb.append((Object) charSequenceRelease);
                            sb.append("，有未读信息");
                            charSequenceRelease = StringBuilderCache.release(sb);
                        } else {
                            C142H c142h5 = c142e3.LJI;
                            if (c142h5 != null) {
                                charSequenceRelease = c142h5.LIZIZ;
                            }
                        }
                        accessibilityNodeInfoCompat.setContentDescription(charSequenceRelease);
                    }
                }
            });
        }
        final SkyLightCenterView skyLightCenterView4 = this.o;
        if (skyLightCenterView4 != null) {
            if (c142fLJFF != null) {
                c142c2 = c142fLJFF.LIZIZ;
            }
            skyLightCenterView4.f10080m.setVisibility(4);
            if (c142c2 != null && c142c2.LJIIJJI != null) {
                BaseImageUrlModel baseImageUrlModel = c142c2.LJIIJJI;
                if (baseImageUrlModel != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(baseImageUrlModel);
                    lightenImageRequestBuilderLoad.with(skyLightCenterView4.getContext());
                    lightenImageRequestBuilderLoad.callerId("SkyLightCenterView");
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.142w
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            SkyLightCenterView skyLightCenterView5 = skyLightCenterView4;
                            skyLightCenterView5.LIZ(skyLightCenterView5.f10080m, c142c2);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            if (bitmap == null) {
                                SkyLightCenterView skyLightCenterView5 = skyLightCenterView4;
                                skyLightCenterView5.LIZ(skyLightCenterView5.f10080m, c142c2);
                                return;
                            }
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(skyLightCenterView4.getContext().getResources(), bitmap);
                            int iDip2Px = (int) UIUtils.dip2Px(skyLightCenterView4.getContext(), 16.0f);
                            int i5 = 0;
                            bitmapDrawable.setBounds(0, 0, (int) ((bitmap.getWidth() / bitmap.getHeight()) * iDip2Px), iDip2Px);
                            skyLightCenterView4.f10080m.setCompoundDrawables(bitmapDrawable, null, null, null);
                            skyLightCenterView4.f10080m.setBackground(null);
                            DmtGradientDrawableTextView dmtGradientDrawableTextView = skyLightCenterView4.f10080m;
                            if (!c142c2.LIZ) {
                                i5 = 4;
                            }
                            dmtGradientDrawableTextView.setVisibility(i5);
                        }
                    });
                }
            } else {
                skyLightCenterView4.LIZ(skyLightCenterView4.f10080m, c142c2);
                if (FollowSkylightAvatarSizeOptExp.LIZLLL > 0) {
                    int iDp2px = UnitUtils.dp2px(6.0d);
                    skyLightCenterView4.f10080m.setPadding(iDp2px, 0, iDp2px, 0);
                }
            }
        }
        SkyLightCenterView skyLightCenterView5 = this.o;
        if (skyLightCenterView5 != null && c142fLJFF != null && (c202428142l = c142fLJFF.LIZJ) != null) {
            CircleImageView circleImageView = skyLightCenterView5.n;
            if (c202428142l.LIZ) {
                i4 = 0;
            }
            circleImageView.setVisibility(i4);
            FrescoHelper.LJIIJJI(c202428142l.LIZIZ, skyLightCenterView5.n);
        }
        SkyLightCenterView skyLightCenterView6 = this.o;
        if (skyLightCenterView6 != null) {
            skyLightCenterView6.requestLayout();
        }
        SkyLightCenterView skyLightCenterView7 = this.o;
        if (skyLightCenterView7 != null && (previewContainer = skyLightCenterView7.getPreviewContainer()) != null) {
            previewContainer.setRadius((skyLightCenterView7.getPreviewContainerWidth() * 1.0f) / 2);
        }
        TextView textView = this.h;
        if (c142fLJFF == null || (str = c142fLJFF.LIZLLL) == null) {
            str = "";
        }
        textView.setText(str);
        if (c142fLJFF != null && (c142h = c142fLJFF.LJ) != null) {
            C0HHR.LJ(this.h, new C0T9N() { // from class: X.142y
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    CharSequence charSequence = c142h.LIZ;
                    if (charSequence != null) {
                        accessibilityNodeInfoCompat.setClassName(charSequence);
                    }
                    CharSequence charSequence2 = c142h.LIZIZ;
                    if (charSequence2 != null) {
                        accessibilityNodeInfoCompat.setContentDescription(charSequence2);
                    }
                }
            });
        }
        if (C018V.LIZ) {
            this.h.setVisibility(8);
        }
        if (c142fLJFF != null && (c142e = c142fLJFF.LIZ) != null && c142e.LJ && (c142e2 = c142fLJFF.LIZ) != null && c142e2.LIZJ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.itemView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredWidth = this.h.getMeasuredWidth();
            Pair<Integer, Integer> pairO2 = o2();
            int iIntValue2 = pairO2.getFirst().intValue() + ((pairO2.getSecond().intValue() - measuredWidth) / 2);
            ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
            boolean z3 = layoutParams instanceof RelativeLayout.LayoutParams;
            if (z3) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.removeRule(13);
                }
                if (z3 && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.setMarginStart(iIntValue2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams3 = this.h.getLayoutParams();
            boolean z4 = layoutParams3 instanceof RelativeLayout.LayoutParams;
            if (z4) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                if (layoutParams4 != null) {
                    layoutParams4.addRule(13);
                }
                if (z4 && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.setMarginStart(0);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams3);
        }
        int i5 = FollowSkylightAvatarSizeOptExp.LJ;
        if (i5 > 66) {
            this.h.setMaxWidth(UnitUtils.dp2px(i5));
        }
        SkyLightCenterView skyLightCenterView8 = this.o;
        if (skyLightCenterView8 != null && skyLightCenterView8.LIZIZ(FollowSkylightAvatarSizeOptExp.LIZLLL)) {
            k2();
            m2();
            TextView textView2 = this.g;
            try {
                Constructor constructor = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
                Object[] objArr = new Object[1];
                ViewGroup.LayoutParams layoutParams5 = textView2.getLayoutParams();
                if (layoutParams5 == null) {
                    layoutParams5 = EasyReflectKt.__generateDefaultLayoutParams(textView2);
                }
                objArr[0] = layoutParams5;
                Object objNewInstance = constructor.newInstance(objArr);
                Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance(…tLayoutParams()\n        )");
                ILayoutParamsEnv iLayoutParamsEnv = (ILayoutParamsEnv) objNewInstance;
                MarginLayoutParamsEnv marginLayoutParamsEnv = (MarginLayoutParamsEnv) iLayoutParamsEnv;
                marginLayoutParamsEnv.setWidth(UnitUtils.dp2px(80.0d));
                marginLayoutParamsEnv.setHeight(UnitUtils.dp2px(15.0d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, iLayoutParamsEnv.getTarget());
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem8", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ViewGroup viewGroup = this.j;
            try {
                Constructor constructor2 = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
                Object[] objArr2 = new Object[1];
                ViewGroup.LayoutParams layoutParams6 = viewGroup.getLayoutParams();
                if (layoutParams6 == null) {
                    layoutParams6 = EasyReflectKt.__generateDefaultLayoutParams(viewGroup);
                }
                objArr2[0] = layoutParams6;
                Object objNewInstance2 = constructor2.newInstance(objArr2);
                Intrinsics.checkExpressionValueIsNotNull(objNewInstance2, "constructor.newInstance(…tLayoutParams()\n        )");
                ILayoutParamsEnv iLayoutParamsEnv2 = (ILayoutParamsEnv) objNewInstance2;
                ((MarginLayoutParamsEnv) iLayoutParamsEnv2).setHeight(UnitUtils.dp2px(FollowSkylightAvatarSizeOptExp.LIZLLL + 66.0d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, iLayoutParamsEnv2.getTarget());
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.sky.con.ada.hol.ba.tem8", "chandres6uisi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            this.itemView.requestLayout();
            CrashlyticsWrapper.log(5, "TemplateSkyLightViewHolder", "ViewHolder UI size is inconsistent.");
        }
        if (this.p) {
            FollowLiveSkyLightVHPlayManager followLiveSkyLightVHPlayManagerP2 = p2();
            C141Y c141y2 = this.c;
            followLiveSkyLightVHPlayManagerP2.g = false;
            if (followLiveSkyLightVHPlayManagerP2.e == 1 && (interfaceC19498211Ab = (InterfaceC19498211Ab) followLiveSkyLightVHPlayManagerP2.d.getValue()) != null) {
                interfaceC19498211Ab.unbind();
            }
            followLiveSkyLightVHPlayManagerP2.f = c141y2;
            C141R<Object> c141r2 = followLiveSkyLightVHPlayManagerP2.a;
            if (c141r2 != null) {
                iLJIJI = c141r2.LJIJI(c141y2);
            }
            followLiveSkyLightVHPlayManagerP2.e = iLJIJI;
            if (iLJIJI == 1 && (c141y = followLiveSkyLightVHPlayManagerP2.f) != null && (c939740aS9 = c141y.LIZIZ) != null && (roomLIZJ = c939740aS9.LIZJ()) != null) {
                RoomFeedData roomFeedData = roomLIZJ.roomFeedData;
                if (roomFeedData == null || (followTopAppearance = roomFeedData.getFollowTopAppearance()) == null || (streamCutPosition = followTopAppearance.getCutPosition()) == null) {
                    streamCutPosition = new StreamCutPosition();
                }
                C916150Zq6 c916150Zq6 = new C916150Zq6(streamCutPosition, false, null, false, false, 30);
                InterfaceC19498211Ab interfaceC19498211Ab2 = (InterfaceC19498211Ab) followLiveSkyLightVHPlayManagerP2.d.getValue();
                if (interfaceC19498211Ab2 != null) {
                    interfaceC19498211Ab2.LIZ(roomLIZJ, c916150Zq6, followLiveSkyLightVHPlayManagerP2);
                }
            }
        }
    }

    @Override // X.C142I
    public final void LLIIL(float f) {
        View topRightTagView;
        View topRightTagView2;
        SkyLightCenterView skyLightCenterView;
        View topRightTagView3;
        SkyLightCenterView skyLightCenterView2 = this.o;
        if (skyLightCenterView2 != null && (topRightTagView2 = skyLightCenterView2.getTopRightTagView()) != null && !ViewExtensionsKt.isVisibile(topRightTagView2) && (skyLightCenterView = this.o) != null && (topRightTagView3 = skyLightCenterView.getTopRightTagView()) != null) {
            topRightTagView3.setVisibility(0);
        }
        SkyLightCenterView skyLightCenterView3 = this.o;
        if (skyLightCenterView3 != null && (topRightTagView = skyLightCenterView3.getTopRightTagView()) != null) {
            topRightTagView.setScaleX(f);
            topRightTagView.setScaleY(f);
        }
    }

    @Override // X.C143N
    public final void LJJIJLIJ(float f) {
        FrameLayout primaryCoverMask;
        SkylightLiveCircleView borderCircle;
        if (this.n) {
            SkyLightCenterView skyLightCenterView = this.o;
            if (skyLightCenterView != null && (borderCircle = skyLightCenterView.getBorderCircle()) != null) {
                borderCircle.setFraction(f);
            }
            if (f >= 0.5d) {
                f = Math.abs(f - 1);
            }
            SkyLightCenterView skyLightCenterView2 = this.o;
            CircleImageView primaryCoverView = null;
            if (skyLightCenterView2 != null) {
                primaryCoverView = skyLightCenterView2.getPrimaryCoverView();
            }
            if (primaryCoverView != null) {
                primaryCoverView.setScaleX((float) ((f * (-0.1d)) + 1));
                primaryCoverView.setScaleY((float) ((f * (-0.1d)) + 1));
            }
            SkyLightCenterView skyLightCenterView3 = this.o;
            if (skyLightCenterView3 != null && (primaryCoverMask = skyLightCenterView3.getPrimaryCoverMask()) != null) {
                primaryCoverMask.setScaleX((float) ((f * (-0.1d)) + 1));
                primaryCoverMask.setScaleY((float) ((f * (-0.1d)) + 1));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202436142t(View itemView, SecType secType, C141R c141r) {
        boolean zLJIJ;
        super(itemView, secType);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(secType, "secType");
        this.l = false;
        this.f4130m = c141r;
        if (c141r != null) {
            zLJIJ = c141r.LJIJ();
        } else {
            zLJIJ = false;
        }
        this.n = zLJIJ;
        this.o = (SkyLightCenterView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jb4);
        this.p = c141r != null ? c141r.LJIILLIIL() : false;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 145));
    }
}
