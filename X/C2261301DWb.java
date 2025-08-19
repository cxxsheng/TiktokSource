package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteNetworkState;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewholder.RecentDeleteStatusViewHolder;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261301DWb extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LifecycleOwner a;
    public final Function0<Unit> b;
    public final Function1<Aweme, Unit> c;
    public final Function2<Aweme, Boolean, Unit> d;
    public final int e;
    public final RecentDeleteViewModel f;
    public final List<Aweme> g;
    public int h;
    public RecyclerView i;
    public RecentDeleteNetworkState j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.g).size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.i = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1e74, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C2261311DWc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b, this.d);
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new RecentDeleteStatusViewHolder(context, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        UrlModel cover;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Drawable drawable;
        long j;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        boolean zContains = false;
        if (itemViewType != 0) {
            if (itemViewType != 1 || !(holder instanceof RecentDeleteStatusViewHolder)) {
                return;
            }
            RecentDeleteStatusViewHolder recentDeleteStatusViewHolder = (RecentDeleteStatusViewHolder) holder;
            recentDeleteStatusViewHolder.h2(true);
            RecentDeleteNetworkState recentDeleteNetworkState = this.j;
            if (recentDeleteNetworkState != null) {
                int i2 = C0FWO.LIZ[recentDeleteNetworkState.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            if (((ArrayList) this.g).size() == 0) {
                                recentDeleteStatusViewHolder.h2(false);
                                return;
                            } else {
                                if (recentDeleteStatusViewHolder.e) {
                                    recentDeleteStatusViewHolder.i2((View) recentDeleteStatusViewHolder.j.getValue());
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (recentDeleteStatusViewHolder.e) {
                            recentDeleteStatusViewHolder.i2((View) recentDeleteStatusViewHolder.j.getValue());
                            return;
                        }
                        return;
                    }
                } else {
                    if (((ArrayList) this.g).size() == 0) {
                        if (recentDeleteStatusViewHolder.e) {
                            recentDeleteStatusViewHolder.i2((View) recentDeleteStatusViewHolder.f.getValue());
                            return;
                        }
                        return;
                    }
                    recentDeleteStatusViewHolder.h2(false);
                    return;
                }
            }
            recentDeleteStatusViewHolder.h2(false);
            return;
        }
        if (!(holder instanceof C2261311DWc) || ((ArrayList) this.g).size() == 0) {
            return;
        }
        final Aweme item = (Aweme) ((ArrayList) this.g).get(i);
        final C2261311DWc c2261311DWc = (C2261311DWc) holder;
        c2261311DWc.h = this.h;
        Intrinsics.checkNotNullParameter(item, "item");
        c2261311DWc.i = item;
        c2261311DWc.h2();
        Video video = item.getVideo();
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
        }
        lightenImageRequestBuilderLoad.into(c2261311DWc.g);
        lightenImageRequestBuilderLoad.callerId("RecentDeleteAwemeViewHolder");
        lightenImageRequestBuilderLoad.display(c2261311DWc.k);
        if (c2261311DWc.h == RecentDeleteManagementMode.PREVIEW.getMode()) {
            item.getIsTop();
            int i3 = 8;
            if (C1DXD.LJ(0, item) != 1 && !item.isMeteor() && C21629519e6.LJJJIL(item)) {
                ImageView imageView = c2261311DWc.e;
                if (imageView != null) {
                    if (PhotosService.LIZIZ.LJJIJL(imageView, item)) {
                        i3 = 0;
                    }
                    imageView.setVisibility(i3);
                }
            } else if (C21629519e6.LJJIJIL(item) && !C21629519e6.LJIILL(item) && !C21629519e6.LJJJZ(item)) {
                ImageView imageView2 = c2261311DWc.e;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    PhotosService.LIZIZ.LJJJ().setLivePhotoIcon(imageView2, item);
                }
            } else if (C21629519e6.LJJJJIZL(item)) {
                ImageView imageView3 = c2261311DWc.e;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                    imageView3.setImageResource(R.drawable.__res_0x7f085149);
                }
            } else if (C21629519e6.LJJLIIIJLLLLLLLZ(item)) {
                ImageView imageView4 = c2261311DWc.e;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                    imageView4.setImageResource(R.drawable.__res_0x7f085144);
                }
            } else if (C1073000dv5.LIZJ(item)) {
                ImageView imageView5 = c2261311DWc.e;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                    imageView5.setImageResource(R.drawable.__res_0x7f085140);
                }
            } else if (item.isCopyRightLongVideo() && (lVideoBriefStruct = item.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.episodeType == 1) {
                ImageView imageView6 = c2261311DWc.e;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                    Context context = imageView6.getContext();
                    if (context != null && (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082e46)) != null) {
                        DrawableCompat.setTint(drawable, -1);
                        imageView6.setImageDrawable(drawable);
                    }
                }
            } else if (C21629519e6.LJJIII(item)) {
                ImageView imageView7 = c2261311DWc.e;
                if (imageView7 != null) {
                    imageView7.setVisibility(0);
                    imageView7.setImageResource(R.drawable.__res_0x7f084fc0);
                }
            } else if (C21629519e6.LJJIJL(item)) {
                ImageView imageView8 = c2261311DWc.e;
                if (imageView8 != null) {
                    imageView8.setVisibility(0);
                    imageView8.setImageResource(R.drawable.__res_0x7f0850f0);
                }
            } else {
                ImageView imageView9 = c2261311DWc.e;
                if (imageView9 != null) {
                    imageView9.setVisibility(8);
                }
            }
            AwemeStatus status = item.getStatus();
            if (status != null) {
                j = status.softExpireTime;
            } else {
                j = 0;
            }
            long j2 = (j + 86399) / 86400;
            TextView textView = c2261311DWc.f;
            if (textView != null) {
                String string = c2261311DWc.itemView.getContext().getString(R.string.__res_0x7f11739f, Long.valueOf(j2));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        }
        final CheckBox checkBox = c2261311DWc.d;
        if (checkBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.1CVM
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (checkBox.isPressed()) {
                        c2261311DWc.c.invoke(item, Boolean.valueOf(z));
                    }
                }
            });
        }
        List<String> value = this.f.h.getValue();
        if (value != null) {
            zContains = CollectionsKt___CollectionsKt.contains(value, item.getAid());
        }
        if (c2261311DWc.h == RecentDeleteManagementMode.MANAGE.getMode()) {
            CheckBox checkBox2 = c2261311DWc.d;
            if (checkBox2 != null) {
                checkBox2.setChecked(zContains);
            }
            CheckBox checkBox3 = c2261311DWc.d;
            if (checkBox3 != null) {
                checkBox3.invalidate();
            }
        }
    }

    public C2261301DWb(ViewModelProvider viewModelProvider, FragmentActivity lifecycleOwner, Function0 onImageLoadCompleteListener, Function1 awemePreviewListener, Function2 onAwemeSelectedListener, int i) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onImageLoadCompleteListener, "onImageLoadCompleteListener");
        Intrinsics.checkNotNullParameter(awemePreviewListener, "awemePreviewListener");
        Intrinsics.checkNotNullParameter(onAwemeSelectedListener, "onAwemeSelectedListener");
        this.a = lifecycleOwner;
        this.b = onImageLoadCompleteListener;
        this.c = awemePreviewListener;
        this.d = onAwemeSelectedListener;
        this.e = i;
        RecentDeleteViewModel recentDeleteViewModel = (RecentDeleteViewModel) viewModelProvider.get(RecentDeleteViewModel.class);
        this.f = recentDeleteViewModel;
        this.g = new ArrayList();
        this.h = RecentDeleteManagementMode.PREVIEW.getMode();
        this.j = RecentDeleteNetworkState.Initial;
        recentDeleteViewModel.e.observe(lifecycleOwner, new C0FWW(new ALambdaS897S0100000_13(this, 653)));
        recentDeleteViewModel.f.observe(lifecycleOwner, new C0FWW(new ALambdaS892S0100000_8(this, 383)));
        recentDeleteViewModel.g.observe(lifecycleOwner, new C0FWW(new ALambdaS932S0100000_48(this, 474)));
        recentDeleteViewModel.i.observe(lifecycleOwner, new C0FWW(new ALambdaS932S0100000_48(this, 475)));
    }
}
