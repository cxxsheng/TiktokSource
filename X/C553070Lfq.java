package X;

import Y.ACListenerS1S0400000_2;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgFullScreenAdvanceExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Lfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553070Lfq extends RecyclerView.Adapter<C553110Lfu> {
    public final List<C553100Lft> a;
    public final String b;
    public final int c;
    public final int d;
    public final HashMap<String, String> e;
    public final Function3<C553100Lft, EncryptUrlModel, Integer, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String picKey;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        C553100Lft c553100Lft = this.a.get(adapterPosition);
        String strLIZLLL = c553100Lft.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            picKey = c553100Lft.LIZLLL();
        } else {
            picKey = "default";
        }
        HashMap<String, String> map = this.e;
        Intrinsics.checkNotNullParameter(picKey, "picKey");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", "show");
        c1849320y7D.LJJIFFI("pic_rank", String.valueOf(adapterPosition + 1));
        c1849320y7D.LJJIFFI("pic_key", picKey);
        String str8 = "";
        if (map == null || (str = map.get("enter_from")) == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("enter_from", str);
        if (map == null || (str2 = map.get("enter_method")) == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("enter_method", str2);
        if (map == null || (str3 = map.get("page")) == null) {
            str3 = "";
        }
        c1849320y7D.LJJIFFI("page", str3);
        if (map == null || (str4 = map.get("chat_type")) == null) {
            str4 = "";
        }
        c1849320y7D.LJJIFFI("chat_type", str4);
        if (map == null || (str5 = map.get("to_user_id")) == null) {
            str5 = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str5);
        if (map == null || (str6 = map.get("conversation_id")) == null) {
            str6 = "";
        }
        c1849320y7D.LJJIFFI("conversation_id", str6);
        if (map != null && (str7 = map.get("relation_tag")) != null) {
            str8 = str7;
        }
        c1849320y7D.LJJIFFI("relation_tag", str8);
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("chat_background_setting", c1849320y7D.builder());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b70, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C553110Lfu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean zEquals;
        boolean zEquals2;
        final C553110Lfu holder = (C553110Lfu) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C553100Lft c553100Lft = this.a.get(i);
        View view = holder.itemView;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = this.c;
        layoutParams.height = this.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? encryptUrlModel = new EncryptUrlModel();
        encryptUrlModel.setOid(c553100Lft.LIZIZ());
        encryptUrlModel.setMd5(c553100Lft.LIZ());
        encryptUrlModel.setSkey(c553100Lft.LIZJ());
        objectRef.element = encryptUrlModel;
        if (c553100Lft.LJFF()) {
            TextView textView = holder.c;
            Intrinsics.checkNotNullExpressionValue(textView, "<get-default>(...)");
            C1707880uR5.LJFF(textView);
            ImageView imageView = holder.a;
            Intrinsics.checkNotNullExpressionValue(imageView, "<get-bg>(...)");
            C1707880uR5.LIZLLL(imageView);
        } else if (IMExtensionsKt.isNonNullOrEmpty(c553100Lft.LIZIZ()) && IMExtensionsKt.isNonNullOrEmpty(c553100Lft.LIZJ())) {
            TextView textView2 = holder.c;
            Intrinsics.checkNotNullExpressionValue(textView2, "<get-default>(...)");
            C1707880uR5.LIZLLL(textView2);
            ImageView imageView2 = holder.a;
            Intrinsics.checkNotNullExpressionValue(imageView2, "<get-bg>(...)");
            C1707880uR5.LJFF(imageView2);
            ((EncryptUrlModel) objectRef.element).fetchUrlList("", new InterfaceC558320LoJ() { // from class: X.0Lfs
                @Override // X.InterfaceC558320LoJ
                public final void LIZ(C408980Fu1 result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    List<String> listLIZIZ = result.LIZIZ();
                    if (listLIZIZ != null && CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ) != null) {
                        final C553110Lfu c553110Lfu = holder;
                        final Ref.ObjectRef<EncryptUrlModel> objectRef2 = objectRef;
                        C470940ISb.LIZIZ(new Runnable() { // from class: X.0Lfr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C555440Ljf c555440Ljf = new C555440Ljf(c553110Lfu.a);
                                Ref.ObjectRef<EncryptUrlModel> objectRef3 = objectRef2;
                                ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJIJIIJIL = scaleType;
                                frescoLoadParams.setUsePrivate(true);
                                c555440Ljf.LIZJ(EncryptUrlModel.convert(objectRef3.element, ""));
                                c555440Ljf.LIZ("WallpaperRecommendHolder");
                                c555440Ljf.LIZIZ(new BaseControllerListener<ImageInfo>() { // from class: X.0Ln1
                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFailure(String str, Throwable th) {
                                        super.onFailure(str, th);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onFailure load recommend wallpaper, id=");
                                        sb.append(str);
                                        IMLog.e("WallpaperRecommendAdap", StringBuilderCache.release(sb));
                                    }

                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                        super.onFinalImageSet(str, obj, animatable);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onFinalImageSet() called with: id = ");
                                        sb.append(str);
                                        sb.append(", imageInfo = ");
                                        sb.append(obj);
                                        sb.append(", animatable = ");
                                        sb.append(animatable);
                                        IMLog.LIZIZ("WallpaperRecommendAdap", StringBuilderCache.release(sb));
                                    }
                                });
                                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            }
                        });
                    }
                }

                @Override // X.InterfaceC558320LoJ
                public final void onFailure(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    IMLog.e("WallpaperRecommendAdap", "onFailure load recommend encrypt wallpaper");
                    TextView textView3 = holder.c;
                    Intrinsics.checkNotNullExpressionValue(textView3, "<get-default>(...)");
                    C1707880uR5.LJFF(textView3);
                    ImageView imageView3 = holder.a;
                    Intrinsics.checkNotNullExpressionValue(imageView3, "<get-bg>(...)");
                    C1707880uR5.LIZLLL(imageView3);
                }
            });
        } else {
            TextView textView3 = holder.c;
            Intrinsics.checkNotNullExpressionValue(textView3, "<get-default>(...)");
            C1707880uR5.LIZLLL(textView3);
            ImageView imageView3 = holder.a;
            Intrinsics.checkNotNullExpressionValue(imageView3, "<get-bg>(...)");
            C1707880uR5.LJFF(imageView3);
            C555440Ljf c555440Ljf = new C555440Ljf(holder.a);
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIJIIJIL = scaleType;
            frescoLoadParams.setUsePrivate(true);
            c555440Ljf.LIZ.LIZLLL = c553100Lft.LJ();
            c555440Ljf.LIZ("WallpaperRecommendHolder");
            c555440Ljf.LIZIZ(new BaseControllerListener<ImageInfo>() { // from class: X.0Ln0
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    super.onFailure(str, th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailure load recommend wallpaper, id=");
                    sb.append(str);
                    IMLog.e("WallpaperRecommendAdap", StringBuilderCache.release(sb));
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    super.onFinalImageSet(str, obj, animatable);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFinalImageSet() called with: id = ");
                    sb.append(str);
                    sb.append(", imageInfo = ");
                    sb.append(obj);
                    sb.append(", animatable = ");
                    sb.append(animatable);
                    IMLog.LIZIZ("WallpaperRecommendAdap", StringBuilderCache.release(sb));
                }
            });
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
            zEquals = TextUtils.equals(c553100Lft.LIZIZ(), this.b);
        } else {
            zEquals = TextUtils.equals(c553100Lft.LIZLLL(), this.b);
        }
        if (zEquals) {
            ImageView imageView4 = holder.b;
            Intrinsics.checkNotNullExpressionValue(imageView4, "<get-checkbox>(...)");
            C1707880uR5.LJFF(imageView4);
        } else {
            ImageView imageView5 = holder.b;
            Intrinsics.checkNotNullExpressionValue(imageView5, "<get-checkbox>(...)");
            C1707880uR5.LIZLLL(imageView5);
        }
        if (IMChatThemeEntranceExp.LIZ()) {
            if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
                zEquals2 = TextUtils.equals(c553100Lft.LIZIZ(), this.b);
            } else {
                zEquals2 = TextUtils.equals(c553100Lft.LIZLLL(), this.b);
            }
            if (zEquals2) {
                holder.c.setText("");
            } else {
                holder.c.setText(holder.itemView.getContext().getString(R.string.__res_0x7f114cf2));
            }
        } else if (c553100Lft.LJFF()) {
            holder.c.setGravity(17);
            TextView textView4 = holder.c;
            Intrinsics.checkNotNullExpressionValue(textView4, "<get-default>(...)");
            IMViewExtKt.LJ(textView4, 0);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS1S0400000_2(this, objectRef, holder, c553100Lft, 25));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C553070Lfq(List<C553100Lft> data, String selectedUri, int i, int i2, HashMap<String, String> map, Function3<? super C553100Lft, ? super EncryptUrlModel, ? super Integer, Unit> previewAction) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(selectedUri, "selectedUri");
        Intrinsics.checkNotNullParameter(previewAction, "previewAction");
        this.a = data;
        this.b = selectedUri;
        this.c = i;
        this.d = i2;
        this.e = map;
        this.f = previewAction;
    }
}
