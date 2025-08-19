package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCH extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final C1FCJ b;
    public final Function4<Boolean, UploadPicData, List<MediaData>, Map<UploadPicData, Integer>, Unit> c;
    public int d;
    public EffectSdkInfo e;
    public UploadPicData f;
    public final List<UploadPicData> g;
    public final Map<UploadPicData, Integer> h;
    public Function3<? super Effect, ? super Boolean, ? super Boolean, Integer> i;
    public InterfaceC2307201FCp j;
    public final Lazy k;
    public C1009803qP l;

    /* renamed from: m, reason: collision with root package name */
    public Effect f4867m;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.g).size() + 1;
    }

    public final void LLLLIL() {
        Iterator<UploadPicData> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().setSelectIndex(-1);
        }
        ((LinkedHashMap) this.h).clear();
    }

    public final void hideLoading() {
        C1009803qP c1009803qP = this.l;
        if (c1009803qP != null) {
            ObjectAnimator objectAnimator = c1009803qP.a;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ViewGroup.LayoutParams layoutParams = c1009803qP.itemView.getLayoutParams();
            layoutParams.height = 0;
            layoutParams.width = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1009803qP.itemView, layoutParams);
            c1009803qP.itemView.setVisibility(8);
        }
        notifyDataSetChanged();
    }

    public final List<MediaData> LLLLJI() {
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(((LinkedHashMap) this.h).entrySet(), new Comparator() { // from class: X.02C7
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t3).getValue());
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            UploadPicData uploadPicData = (UploadPicData) ((Map.Entry) it.next()).getKey();
            String imgPath = uploadPicData.getImgPath();
            if (imgPath != null) {
                long duration = uploadPicData.getDuration();
                int mediaType = uploadPicData.getMediaType();
                String id = uploadPicData.getId();
                String str = "";
                if (id == null) {
                    id = "";
                }
                String userName = uploadPicData.getUserName();
                if (userName != null) {
                    str = userName;
                }
                arrayList.add(new MediaData(mediaType, uploadPicData.getWidth(), duration, uploadPicData.getHeight(), imgPath, id, str, "media_tray", uploadPicData.getMimeType()));
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 1;
        }
        return 2;
    }

    public final void LLLLL(C619870OCw c619870OCw) {
        int adapterPosition = c619870OCw.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < ((ArrayList) this.g).size()) {
            int i = this.d;
            if (adapterPosition == i) {
                this.f = null;
                notifyItemChanged(i);
                C1FCJ c1fcj = this.b;
                if (c1fcj != null) {
                    c1fcj.LIZLLL();
                }
                this.d = -1;
                return;
            }
            if (this.b != null) {
                this.b.LJ((UploadPicData) ((ArrayList) this.g).get(adapterPosition), new C1FCK(this, adapterPosition));
            } else {
                this.f = (UploadPicData) ((ArrayList) this.g).get(adapterPosition);
                notifyItemChanged(this.d);
                notifyItemChanged(adapterPosition);
                this.d = adapterPosition;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View view = (View) this.k.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-footerView>(...)");
            C1009803qP c1009803qP = new C1009803qP(view);
            this.l = c1009803qP;
            return c1009803qP;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1db6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C619870OCw c619870OCw = new C619870OCw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FCI
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                boolean z;
                int i2;
                C1FCH c1fch = this.d;
                Function3<? super Effect, ? super Boolean, ? super Boolean, Integer> function3 = c1fch.i;
                boolean z2 = true;
                if (function3 != null && function3.invoke(c1fch.f4867m, Boolean.TRUE, Boolean.FALSE).intValue() == 1) {
                    return;
                }
                C1FCH c1fch2 = this.d;
                EffectSdkInfo effectSdkInfo = c1fch2.e;
                if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                String effect_id = null;
                if (z) {
                    C619870OCw c619870OCw2 = c619870OCw;
                    int adapterPosition = c619870OCw2.getAdapterPosition();
                    if (adapterPosition >= 0 && adapterPosition < ((ArrayList) c1fch2.g).size()) {
                        UploadPicData uploadPicData = (UploadPicData) ((ArrayList) c1fch2.g).get(adapterPosition);
                        if (uploadPicData.getMediaType() == 3) {
                            c1fch2.LLLLIL();
                            c1fch2.LLLLL(c619870OCw2);
                            c1fch2.notifyDataSetChanged();
                        } else {
                            if (uploadPicData.getMediaType() == 1) {
                                c1fch2.f = null;
                                int i3 = c1fch2.d;
                                if (i3 >= 0) {
                                    c1fch2.notifyItemChanged(i3);
                                }
                                c1fch2.d = -1;
                            }
                            if (c1fch2.h.containsKey(uploadPicData)) {
                                uploadPicData.setSelectIndex(-1);
                                Integer numRemove = c1fch2.h.remove(uploadPicData);
                                if (numRemove != null) {
                                    int iIntValue = numRemove.intValue();
                                    Iterator it = ((ArrayList) c1fch2.g).iterator();
                                    while (it.hasNext()) {
                                        UploadPicData uploadPicData2 = (UploadPicData) it.next();
                                        if (uploadPicData2.getSelectIndex() != -1 && uploadPicData2.getSelectIndex() > iIntValue) {
                                            uploadPicData2.setSelectIndex(uploadPicData2.getSelectIndex() - 1);
                                            c1fch2.h.put(uploadPicData2, Integer.valueOf(uploadPicData2.getSelectIndex()));
                                        }
                                    }
                                }
                            } else {
                                EffectSdkInfo effectSdkInfo2 = c1fch2.e;
                                if (effectSdkInfo2 != null) {
                                    i2 = effectSdkInfo2.LIZLLL;
                                } else {
                                    i2 = 0;
                                }
                                if (c1fch2.h.size() < i2) {
                                    int size = c1fch2.h.size() + 1;
                                    c1fch2.h.put(uploadPicData, Integer.valueOf(size));
                                    uploadPicData.setSelectIndex(size);
                                }
                                c1fch2.c.invoke(Boolean.valueOf(z2), uploadPicData, c1fch2.LLLLJI(), c1fch2.h);
                                c1fch2.notifyDataSetChanged();
                            }
                            z2 = false;
                            c1fch2.c.invoke(Boolean.valueOf(z2), uploadPicData, c1fch2.LLLLJI(), c1fch2.h);
                            c1fch2.notifyDataSetChanged();
                        }
                    }
                } else {
                    c1fch2.LLLLL(c619870OCw);
                }
                C1FCH c1fch3 = this.d;
                InterfaceC2307201FCp interfaceC2307201FCp = c1fch3.j;
                if (interfaceC2307201FCp != null) {
                    Effect effect = c1fch3.f4867m;
                    if (effect != null) {
                        effect_id = effect.getEffect_id();
                    }
                    interfaceC2307201FCp.LJIIJ(effect_id, "prop_tray");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(800L);
            }
        });
        return c619870OCw;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean zAreEqual;
        int i2;
        Context context;
        int i3;
        String imgPath;
        String imgPath2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1009803qP) {
            holder.getClass();
            return;
        }
        if (!(holder instanceof C619870OCw)) {
            return;
        }
        C619870OCw c619870OCw = (C619870OCw) holder;
        UploadPicData uploadPicData = (UploadPicData) ((ArrayList) this.g).get(i);
        ImageView imageView = c619870OCw.a;
        UploadPicData uploadPicData2 = this.f;
        if (uploadPicData2 != null && (imgPath = uploadPicData2.getImgPath()) != null && imgPath.length() != 0) {
            String imgPath3 = uploadPicData2.getImgPath();
            if (uploadPicData != null) {
                imgPath2 = uploadPicData.getImgPath();
            } else {
                imgPath2 = null;
            }
            zAreEqual = Intrinsics.areEqual(imgPath3, imgPath2);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c619870OCw.d.getLayoutParams());
        layoutParams.gravity = 8388661;
        Context context2 = c619870OCw.d.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams.topMargin = (int) UIUtils.dip2Px(context2, 3.0f);
        Context context3 = c619870OCw.d.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        layoutParams.rightMargin = (int) UIUtils.dip2Px(context3, 3.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c619870OCw.d, layoutParams);
        View view = c619870OCw.itemView;
        if (uploadPicData.getMediaType() != 1) {
            context = this.a;
            i3 = R.string.__res_0x7f1123aa;
        } else {
            context = this.a;
            i3 = R.string.__res_0x7f1123a8;
        }
        String string = context.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        view.setContentDescription(String.valueOf(string));
        if (uploadPicData.getSelectIndex() != -1) {
            c619870OCw.d.setVisibility(0);
            c619870OCw.d.setText(String.valueOf(uploadPicData.getSelectIndex()));
            c619870OCw.e.setVisibility(8);
        } else {
            c619870OCw.d.setVisibility(8);
        }
        Uri uriLJII = FileAdapterUtils.LJII(uploadPicData.getImgPath());
        Context context4 = c619870OCw.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context4, 50.0f);
        if (uploadPicData.getMediaType() == 3) {
            AVFrescoHelper.bindGifImage(c619870OCw.b, uriLJII.toString(), iDip2Px, iDip2Px);
        } else {
            AVFrescoHelper.bindImage(c619870OCw.b, uriLJII, iDip2Px, iDip2Px);
        }
        if (uploadPicData.getMediaType() == 2) {
            float duration = (uploadPicData.getDuration() * 1.0f) / 1000;
            TextView textView = c619870OCw.c;
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(duration)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append('s');
            textView.setText(StringBuilderCache.release(sb));
            textView.setVisibility(0);
            return;
        }
        c619870OCw.c.setVisibility(8);
    }

    public C1FCH(FragmentActivity context, C1FCJ c1fcj, boolean z, Function4 multiSelectAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiSelectAction, "multiSelectAction");
        this.a = context;
        this.b = c1fcj;
        this.c = multiSelectAction;
        this.d = -1;
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 333));
    }
}
