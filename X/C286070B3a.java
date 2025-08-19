package X;

import Y.ACListenerS19S0200000_6;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LivePadAdaptMultiWin;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.LiveCoverOptView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286070B3a extends C0BF6<Room> {
    public static int w = -1;
    public static int x = -1;
    public static int y = -1;
    public final ViewGroup c;
    public final TextView d;
    public final HSImageView e;
    public final HSImageView f;
    public final TextView g;
    public final View h;
    public final TextView i;
    public final ImageView j;
    public final View k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f1376m;
    public Room n;
    public int o;
    public InterfaceC285700B1p p;
    public C285670B1m q;
    public int r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final LiveCoverOptView f1377t;
    public boolean u;
    public ViewOnLayoutChangeListenerC286080B3b v;

    @Override // X.C0BF6
    public final void unbind() {
        ViewGroup viewGroup;
        super.unbind();
        ViewOnLayoutChangeListenerC286080B3b viewOnLayoutChangeListenerC286080B3b = this.v;
        if (viewOnLayoutChangeListenerC286080B3b != null && (viewGroup = this.c) != null) {
            viewGroup.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC286080B3b);
        }
        this.v = null;
    }

    public final void k2(int i, int i2) {
        int i3;
        int i4;
        if (this.u) {
            i3 = x;
        } else {
            i3 = y;
        }
        w = i3;
        if (i3 <= 0) {
            w = (this.c.getMeasuredWidth() - 3) / 2;
        }
        if (this.u) {
            x = w;
        } else {
            y = w;
        }
        if (i > 0 && i2 > 0) {
            i4 = (w * i2) / i;
        } else {
            i4 = w;
        }
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        int i5 = layoutParams.width;
        int i6 = w;
        if (i5 == i6 && layoutParams.height == i4) {
            return;
        }
        layoutParams.width = i6;
        layoutParams.height = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C286070B3a(View itemView, ViewGroup parent) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.c = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_e_res_0x7f0a65d0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a6r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m9p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pzo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_8_res_0x7f0a6617);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o___res_0x7f0a65f1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o___res_0x7f0a65f0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.f1376m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o5y);
        Intrinsics.checkNotNullExpressionValue(C1621630sBy.LJJIII(R.string.__res_0x7f11aeb2), "getString(...)");
        this.r = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d6e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.f1377t = (LiveCoverOptView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0B3b, android.view.View$OnLayoutChangeListener] */
    @Override // X.C0BF6
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public final void bind(Room room, int i) {
        String strLJJIII;
        boolean z;
        String realNickName;
        this.n = room;
        this.o = i;
        String city = null;
        if (room != null) {
            if (!LivePadAdaptMultiWin.shouldAdapt()) {
                ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                int i2 = this.r;
                layoutParams.width = i2;
                layoutParams.height = (i2 * CameraPositionSearchWaitTime.DEFAULT) / 164;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
            }
            View view = this.k;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.j.setVisibility(8);
            User owner = room.getOwner();
            C300580BjZ liveHashTagInfo = room.getLiveHashTagInfo();
            if (TextUtils.isEmpty(room.getTitle())) {
                C0B3E c0b3e = C0B3E.LIZ;
                if (c0b3e.getValue() != null && c0b3e.getValue().LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "";
                if (z) {
                    if (liveHashTagInfo != null) {
                        this.d.setText(liveHashTagInfo.LIZIZ);
                    } else if (owner != null) {
                        this.d.setText(owner.getRealNickName());
                    } else {
                        this.d.setText("");
                    }
                } else {
                    TextView textView = this.d;
                    if (owner != null && (realNickName = owner.getRealNickName()) != null) {
                        str = realNickName;
                    }
                    textView.setText(str);
                }
            } else if (liveHashTagInfo != null) {
                this.d.setText(C1878570ysO.LIZ("%s#%s", room.getTitle(), liveHashTagInfo.LIZIZ));
            } else {
                this.d.setText(room.getTitle());
            }
            if (room.isMediaRoom()) {
                TextView textView2 = this.i;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                User owner2 = room.getOwner();
                if (owner2 != null && !TextUtils.isEmpty(owner2.getRealNickName())) {
                    TextView textView3 = this.d;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    this.d.setText(owner2.getRealNickName());
                }
            }
            final ImageModel cover = room.getCover();
            if (cover != null && !Lists.isEmpty(cover.getUrls())) {
                TransmitHandler transmitHandler = ImageLoader.LIZ;
                C286290B3w c286290B3w = new C286290B3w(cover);
                c286290B3w.LJI = true;
                c286290B3w.LJFF = false;
                c286290B3w.LIZ(this.e);
                if (LivePadAdaptMultiWin.shouldAdapt()) {
                    ?? r1 = new View.OnLayoutChangeListener() { // from class: X.0B3b
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                            this.a.k2(cover.getWidth(), cover.getHeight());
                        }
                    };
                    ViewGroup viewGroup = this.c;
                    if (viewGroup != 0) {
                        viewGroup.addOnLayoutChangeListener(r1);
                    }
                    this.v = r1;
                }
            } else {
                this.e.setImageResource(R.drawable.__res_0x7f0866a6);
                if (cover == null) {
                    k2(0, 0);
                } else {
                    k2(cover.width, cover.height);
                }
            }
            ImageModel feedRoomLabel = room.getFeedRoomLabel();
            if (feedRoomLabel != null && !Lists.isEmpty(feedRoomLabel.getUrls())) {
                this.f.setVisibility(0);
                ImageLoader.LJIILLIIL(this.f, feedRoomLabel, new ImageLoadListenerAdapter() { // from class: X.0B3W
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadSuccess(IImageModel iImageModel, int i3, int i4, boolean z2) {
                        ViewGroup.LayoutParams layoutParams2 = this.LIZ.f.getLayoutParams();
                        layoutParams2.width = (int) (layoutParams2.height * (i3 / i4));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.f, layoutParams2);
                    }
                }, feedRoomLabel.isAnimated());
            } else {
                this.f.setVisibility(8);
            }
            Room room2 = this.n;
            if (room2 != null) {
                TextView textView4 = this.l;
                if (room2.getStatus() == 4) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aeb4);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aeb3);
                }
                textView4.setText(strLJJIII);
                if (room2.getStatus() == 4) {
                    this.g.setVisibility(4);
                } else if (C946830ada.LIZJ()) {
                    this.g.setText(C946830ada.LIZ(room2));
                    if (C946830ada.LJ(room2)) {
                        this.g.setVisibility(8);
                    } else {
                        this.g.setVisibility(0);
                    }
                } else {
                    this.g.setVisibility(0);
                    this.g.setText(C946830ada.LIZLLL(room2));
                }
                View view3 = this.f1376m;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            if (owner != null) {
                city = owner.getCity();
            }
            if (StringUtils.isEmpty(city)) {
                this.i.setVisibility(8);
                View view4 = this.h;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
            } else {
                this.i.setText(city);
                this.i.setVisibility(0);
            }
            UIUtils.setViewVisibility(this.f, 8);
            UIUtils.setViewVisibility(this.s, 8);
            this.f1377t.setVisibility(0);
            this.f1377t.LIZJ(room);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS19S0200000_6(this, room, 159));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
    }
}
