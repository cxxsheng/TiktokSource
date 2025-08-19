package X;

import X.C5664022p;
import Y.ACListenerS4S0300000_2;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.CastProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.friends.ui.GroupedAvatars;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDV, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DDV extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C5664022p a;
    public final Function1<EffectGame, Unit> b;
    public final Function1<EffectGame, Unit> c;
    public final List<EffectGame> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (((EffectGame) ((ArrayList) this.d).get(i)).getEffectId() != null) {
            return r0.hashCode();
        }
        return 0L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C5664022p c5664022p = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c7e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1DDW(c5664022p, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int iIntValue;
        int iIntValue2;
        String strRelease;
        Object tag;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1DDW) {
            final C1DDW c1ddw = (C1DDW) holder;
            final EffectGame effectGame = (EffectGame) ((ArrayList) this.d).get(i);
            c1ddw.getClass();
            Intrinsics.checkNotNullParameter(effectGame, "effectGame");
            if (effectGame.isMockData()) {
                View view = c1ddw.k;
                if (view != null) {
                    C1707880uR5.LIZLLL(view);
                }
                DuxTextView duxTextView = c1ddw.g;
                if (duxTextView != null) {
                    C1707880uR5.LIZLLL(duxTextView);
                }
                DuxTextView duxTextView2 = c1ddw.h;
                if (duxTextView2 != null) {
                    C1707880uR5.LIZLLL(duxTextView2);
                }
                View view2 = c1ddw.j;
                if (view2 != null) {
                    C1707880uR5.LIZLLL(view2);
                }
                RemoteImageView remoteImageView = c1ddw.f;
                if (remoteImageView != null) {
                    remoteImageView.setBackground(ContextCompat.getDrawable(c1ddw.itemView.getContext(), R.drawable.im_social_effect_dialog_recommend_item_bg));
                    return;
                }
                return;
            }
            effectGame.setShowPosition(i);
            c1ddw.c.invoke(effectGame);
            DuxTextView duxTextView3 = c1ddw.g;
            if (duxTextView3 != null) {
                duxTextView3.setText(effectGame.getTitle());
            }
            DuxTextView duxTextView4 = c1ddw.g;
            if (duxTextView4 != null) {
                C1707880uR5.LJFF(duxTextView4);
            }
            DuxTextView duxTextView5 = c1ddw.h;
            if (duxTextView5 != null) {
                duxTextView5.setText(c1ddw.f4688m.LJJIII());
            }
            DuxTextView duxTextView6 = c1ddw.h;
            if (duxTextView6 != null) {
                C1707880uR5.LJFF(duxTextView6);
            }
            DuxTextView duxTextView7 = c1ddw.h;
            if (duxTextView7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView7, new ACListenerS4S0300000_2(duxTextView7, effectGame, c1ddw, 103));
            }
            if (!c1ddw.f4688m.LJJIIZ()) {
                View view3 = c1ddw.j;
                if (view3 != null) {
                    C1707880uR5.LIZLLL(view3);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                List<EffectGame.FriendInfo> friendInfo = effectGame.getFriendInfo();
                if (friendInfo != null) {
                    Iterator<T> it = friendInfo.iterator();
                    while (it.hasNext()) {
                        final UrlModel avatarThumb = ((EffectGame.FriendInfo) it.next()).getAvatarThumb();
                        if (avatarThumb != null) {
                            arrayList.add(new InterfaceC552480Let() { // from class: X.0YSR
                                @Override // X.InterfaceC552480Let
                                public final UrlModel getAvatar() {
                                    return avatarThumb;
                                }
                            });
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    View view4 = c1ddw.j;
                    if (view4 != null) {
                        C1707880uR5.LIZLLL(view4);
                    }
                } else {
                    View view5 = c1ddw.j;
                    if (view5 != null) {
                        C1707880uR5.LJFF(view5);
                    }
                    GroupedAvatars groupedAvatars = c1ddw.i;
                    if (groupedAvatars != null) {
                        groupedAvatars.LIZIZ(CollectionsKt___CollectionsKt.take(arrayList, c1ddw.f4688m.LJIJI()));
                    }
                    DuxTextView duxTextView8 = c1ddw.l;
                    if (duxTextView8 != null) {
                        Integer friendCount = effectGame.getFriendCount();
                        if (friendCount != null) {
                            iIntValue = friendCount.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iIntValue > c1ddw.f4688m.LJIJJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c1ddw.f4688m.LJIJJ());
                            sb.append("+ ");
                            sb.append(c1ddw.f4688m.LJIJ());
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            Integer friendCount2 = effectGame.getFriendCount();
                            if (friendCount2 != null) {
                                iIntValue2 = friendCount2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            sb2.append(iIntValue2);
                            sb2.append(' ');
                            sb2.append(c1ddw.f4688m.LJIJ());
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        duxTextView8.setText(strRelease);
                    }
                }
            }
            Integer parseBgColor = effectGame.getParseBgColor();
            if (parseBgColor == null) {
                View view6 = c1ddw.k;
                if (view6 != null) {
                    C1707880uR5.LIZLLL(view6);
                }
            } else {
                View view7 = c1ddw.k;
                if (view7 != null) {
                    C1707880uR5.LJFF(view7);
                }
                int iIntValue3 = parseBgColor.intValue();
                String str = String.format("%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((iIntValue3 >> 16) & 255), Integer.valueOf((iIntValue3 >> 8) & 255), Integer.valueOf(iIntValue3 & 255)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#00");
                sb3.append(str);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("#1A");
                sb4.append(str);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("#99");
                sb5.append(str);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("#FF");
                sb6.append(str);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("#FF");
                sb7.append(str);
                int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb3)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb4)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb5)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb6)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb7))};
                float dp2px = UnitExtKt.getDp2px(12.0f);
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, dp2px, dp2px, dp2px, dp2px};
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setUseLevel(false);
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColors(iArr, new float[]{0.0f, 0.05f, 0.193f, 0.333f, 1.0f});
                View view8 = c1ddw.k;
                if (view8 != null) {
                    view8.setBackground(gradientDrawable);
                }
            }
            RemoteImageView remoteImageView2 = c1ddw.f;
            if (remoteImageView2 != null) {
                tag = remoteImageView2.getTag(R.id.k63);
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, effectGame.getCoverUrl())) {
                return;
            }
            RemoteImageView remoteImageView3 = c1ddw.f;
            if (remoteImageView3 != null) {
                remoteImageView3.setTag(R.id.k63, effectGame.getCoverUrl());
            }
            C555440Ljf c555440Ljf = new C555440Ljf(c1ddw.f);
            String coverUrl = effectGame.getCoverUrl();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = coverUrl;
            frescoLoadParams.LJFF = c1ddw.d;
            frescoLoadParams.LJI = c1ddw.e;
            c555440Ljf.LIZ("cause_EffectGameRecommendViewHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            if (effectGame.getParseBgColor() == null) {
                c555440Ljf.LIZIZ(new BaseControllerListener<ImageInfo>() { // from class: X.025H
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                        final C5664022p c5664022p;
                        ImageInfo imageInfo = (ImageInfo) obj;
                        Intrinsics.checkNotNullParameter(id, "id");
                        if (effectGame.getParseBgColor() == null) {
                            if (imageInfo != null) {
                                imageInfo.getWidth();
                            }
                            if (imageInfo instanceof CloseableStaticBitmap) {
                                final Bitmap bitmap = ((CloseableBitmap) imageInfo).getUnderlyingBitmap();
                                if ((bitmap != null && bitmap.isRecycled()) || (c5664022p = c1ddw.a) == null) {
                                    return;
                                }
                                final EffectGame effectGame2 = effectGame;
                                Intrinsics.checkNotNull(bitmap);
                                Intrinsics.checkNotNullParameter(effectGame2, "effectGame");
                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                ConcurrentHashMap<String, Pair<Boolean, Integer>> concurrentHashMap = C5664022p.j;
                                if (concurrentHashMap != null && concurrentHashMap.get(effectGame2.getParseColorCacheKey()) != null) {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("no need to parseBgColor effectid ");
                                    sb8.append(effectGame2.getEffectId());
                                    sb8.append(' ');
                                    C5665022q.LIZIZ(StringBuilderCache.release(sb8));
                                    return;
                                }
                                if (C5664022p.j == null) {
                                    C5664022p.j = new ConcurrentHashMap<>();
                                }
                                ConcurrentHashMap<String, Pair<Boolean, Integer>> concurrentHashMap2 = C5664022p.j;
                                if (concurrentHashMap2 != null) {
                                    concurrentHashMap2.put(effectGame2.getParseColorCacheKey(), new Pair<>(Boolean.FALSE, null));
                                }
                                final long jCurrentTimeMillis = System.currentTimeMillis();
                                final String effectId = String.valueOf(effectGame2.getEffectId());
                                final Function2<String, Integer, Unit> function2 = new Function2<String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameViewModel$parseBgColor$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(String str2, Integer num) {
                                        String effectid = str2;
                                        Integer num2 = num;
                                        Intrinsics.checkNotNullParameter(effectid, "effectid");
                                        if (num2 != null) {
                                            ConcurrentHashMap<String, Pair<Boolean, Integer>> concurrentHashMap3 = C5664022p.j;
                                            if (concurrentHashMap3 != null) {
                                                concurrentHashMap3.put(effectGame2.getParseColorCacheKey(), new Pair<>(Boolean.TRUE, num2));
                                            }
                                            effectGame2.setParseBgColor(num2);
                                            c5664022p.b.setValue(effectGame2);
                                            c5664022p.getClass();
                                            ConcurrentHashMap<String, Pair<Boolean, Integer>> concurrentHashMap4 = C5664022p.j;
                                            if (concurrentHashMap4 != null) {
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                for (Map.Entry<String, Pair<Boolean, Integer>> entry : concurrentHashMap4.entrySet()) {
                                                    if (entry.getValue().getFirst().booleanValue() && entry.getValue().getSecond() != null) {
                                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                                if (!linkedHashMap.isEmpty()) {
                                                    String repoName = C5664022p.g;
                                                    Intrinsics.checkNotNullParameter(repoName, "repoName");
                                                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
                                                    Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                                                    String str3 = C5664022p.i;
                                                    try {
                                                        if (linkedHashMap == null) {
                                                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(str3);
                                                        } else {
                                                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(str3, GsonUtil.toJson(linkedHashMap));
                                                        }
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.man10.EffectGameViewModel", "saveParseColor", "java/lang/Exception", ProfileManager.VERSION);
                                                        StringBuilder sb9 = StringBuilderCache.get();
                                                        sb9.append("can storeGsonObject ");
                                                        sb9.append(Map.class.getSimpleName());
                                                        sb9.append(", key=");
                                                        sb9.append(str3);
                                                        ALog.w("CommonKevaUtils", StringBuilderCache.release(sb9), e);
                                                    }
                                                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "ch.kb saveParseColor " + linkedHashMap.size(), null);
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                Intrinsics.checkNotNullParameter(effectId, "effectId");
                                if (bitmap.isRecycled()) {
                                    function2.invoke(effectId, null);
                                } else {
                                    Observable.fromCallable(new Callable() { // from class: X.0OCz
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            int iHSVToColor;
                                            C5664022p c5664022p2 = c5664022p;
                                            Bitmap bitmap2 = bitmap;
                                            c5664022p2.getClass();
                                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                                            int width = bitmap2.getWidth();
                                            int height = bitmap2.getHeight();
                                            int iMin = Math.min(width, 400);
                                            int iMin2 = Math.min(height, 400);
                                            boolean z = false;
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, Math.max(0, height - iMin2), iMin, iMin2);
                                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                            C1DDX c1ddx = C5664022p.f;
                                            float fLIZ = c1ddx.LIZ();
                                            float fLJIILL = c1ddx.LJIILL();
                                            HashMap map = new HashMap();
                                            int width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                                            int height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                                            int i2 = width2 * height2;
                                            int[] iArr2 = new int[i2];
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iArr2, 0, width2, 0, 0, width2, height2);
                                            for (int i3 = 0; i3 < i2; i3++) {
                                                int i4 = iArr2[i3];
                                                map.put(Integer.valueOf(i4), Integer.valueOf(((Number) map.getOrDefault(Integer.valueOf(i4), 0)).intValue() + 1));
                                            }
                                            int i5 = -1;
                                            int i6 = 0;
                                            for (Map.Entry entry : map.entrySet()) {
                                                int iIntValue4 = ((Number) entry.getKey()).intValue();
                                                int iIntValue5 = ((Number) entry.getValue()).intValue();
                                                if (iIntValue5 > i6) {
                                                    i6 = iIntValue5;
                                                    i5 = iIntValue4;
                                                }
                                            }
                                            float[] fArr2 = new float[3];
                                            Color.colorToHSV(i5, fArr2);
                                            int iRed = Color.red(i5);
                                            int iGreen = Color.green(i5);
                                            int iBlue = Color.blue(i5);
                                            if (fArr2[1] == 0.0f) {
                                                z = true;
                                            }
                                            if (z) {
                                                fArr2[2] = fArr2[2] * fLIZ;
                                                iHSVToColor = Color.HSVToColor(fArr2);
                                            } else {
                                                float fMax = (float) Math.max(0.2d, Math.min(0.9d, fArr2[1] * (((float) Math.exp((-fLJIILL) * ((((iRed * 0.299f) + (iGreen * 0.587f)) + (iBlue * 0.114f)) / 255.0f))) + 1.0f)));
                                                float f = fArr2[2] * fLIZ;
                                                fArr2[1] = fMax;
                                                fArr2[2] = f;
                                                iHSVToColor = CastProtectorUtils.HSVToColor(Color.alpha(i5), fArr2);
                                            }
                                            C1DDX c1ddx2 = C5664022p.f;
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("mainColor ");
                                            sb9.append(iHSVToColor);
                                            sb9.append(" cost ");
                                            sb9.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                                            sb9.append(' ');
                                            sb9.append(ThreadMethodProxy.currentThread().getName());
                                            C5665022q.LIZIZ(StringBuilderCache.release(sb9));
                                            return Integer.valueOf(iHSVToColor);
                                        }
                                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C5666022r(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameViewModel$parseBgColor$3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                            Integer num2 = num;
                                            Function2<String, Integer, Unit> function22 = function2;
                                            if (function22 != null) {
                                                function22.invoke(effectId, num2);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }), new C5666022r(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameViewModel$parseBgColor$4
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                            Throwable th2 = th;
                                            Function2<String, Integer, Unit> function22 = function2;
                                            if (function22 != null) {
                                                function22.invoke(effectId, null);
                                            }
                                            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("parseBgColor error ");
                                            sb9.append(th2);
                                            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb9));
                                            return Unit.INSTANCE;
                                        }
                                    }));
                                }
                            }
                        }
                    }
                });
            }
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1DDV(C5664022p c5664022p, Function1<? super EffectGame, Unit> onItemClick, Function1<? super EffectGame, Unit> onItemShow) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onItemShow, "onItemShow");
        this.a = c5664022p;
        this.b = onItemClick;
        this.c = onItemShow;
        this.d = new ArrayList();
        setHasStableIds(true);
    }
}
