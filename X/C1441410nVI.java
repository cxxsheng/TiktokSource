package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0200000_30;
import Y.ASListenerS0S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.dislike.NotificationSettingBottomDialog;
import com.bytedance.android.livesdk.dynamic.util.OffsetLinearLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441410nVI extends C04YA implements InterfaceC1441330nVA {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f3332t = 0;
    public boolean c;
    public boolean d;
    public View e;
    public RecyclerView f;
    public C849740XEz g;
    public C1441290nV6 h;
    public ImageView j;
    public TextView k;
    public Toolbar l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f3333m;
    public TextView n;
    public TextView o;
    public TextView p;
    public ImageView q;
    public View r;
    public final boolean s = C0DT6.LIZ();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/notification/notificationsetting/AnchorPushSettingFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorPushSettingFragment";
    }

    @Override // X.InterfaceC1441330nVA
    public final void jI(boolean z) {
        this.d = z;
        this.c = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        FragmentActivity activity;
        Window window;
        super.onActivityCreated(bundle);
        C1776406ql.LIZ(getActivity());
        if (this.s && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            Class<?> cls = window.getClass();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
                int i = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                Class<?> cls2 = Integer.TYPE;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod("setExtraFlags", cls2, cls2), window, new Object[]{Integer.valueOf(i), Integer.valueOf(i)});
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 8192);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.sta14.ies6", "miu1", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    declaredField2.setInt(attributes, declaredField.getInt(null) | declaredField2.getInt(attributes));
                    window.setAttributes(attributes);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.sta14.ies6", "flysestabarligmod1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                    C071K.LIZJ.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 8192);
                }
            }
        }
    }

    @Override // X.InterfaceC1441330nVA
    public final void H6(boolean z, boolean z2) {
        LinearLayout linearLayout;
        this.d = z;
        this.c = false;
        if (!z2 && (linearLayout = this.f3333m) != null) {
            linearLayout.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [X.0mdH] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C849740XEz c849740XEz;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.f = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new OffsetLinearLayoutManager(getActivity()));
        }
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bkq);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.l = (Toolbar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v3q);
        this.f3333m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r36);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6o);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0t7_res_0x7f0aaea2);
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a7e2));
        }
        TextView textView2 = this.p;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a7dd));
        }
        if (this.s) {
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
            }
            Toolbar toolbar = this.l;
            if (toolbar != null) {
                toolbar.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062128));
            }
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0866fb);
            }
            View view2 = this.e;
            if (view2 != null) {
                view2.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062128));
            }
            TextView textView4 = this.n;
            if (textView4 != null) {
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
            }
            ImageView imageView2 = this.q;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f08631e);
            }
            TextView textView5 = this.p;
            if (textView5 != null) {
                textView5.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
            }
            TextView textView6 = this.o;
            if (textView6 != null) {
                textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d67));
            }
            TextView textView7 = this.n;
            if (textView7 != null) {
                textView7.setBackgroundResource(R.drawable.__res_0x7f086f81);
            }
            View view3 = this.r;
            if (view3 != null) {
                view3.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f06212c));
            }
        } else {
            TextView textView8 = this.k;
            if (textView8 != null) {
                textView8.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d74));
            }
            Toolbar toolbar2 = this.l;
            if (toolbar2 != null) {
                toolbar2.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062129));
            }
            ImageView imageView3 = this.j;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f0866fa);
            }
            View view4 = this.e;
            if (view4 != null) {
                view4.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062129));
            }
            TextView textView9 = this.n;
            if (textView9 != null) {
                textView9.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d6d));
            }
            ImageView imageView4 = this.q;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f0863c3);
            }
            TextView textView10 = this.p;
            if (textView10 != null) {
                textView10.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d6d));
            }
            TextView textView11 = this.o;
            if (textView11 != null) {
                textView11.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d64));
            }
            TextView textView12 = this.n;
            if (textView12 != null) {
                textView12.setBackgroundResource(R.drawable.__res_0x7f086f80);
            }
            View view5 = this.r;
            if (view5 != null) {
                view5.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f06212b));
            }
        }
        ImageView imageView5 = this.j;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS40S0100000_2(this, 820));
        }
        TextView textView13 = this.n;
        if (textView13 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView13, new ACListenerS40S0100000_2(this, 821));
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS0S0100000_2(this, 0));
        }
        C1441290nV6 c1441290nV6 = new C1441290nV6(new C1441310nV8(), this);
        this.h = c1441290nV6;
        c1441290nV6.LIZLLL = getContext();
        final C1441290nV6 c1441290nV62 = this.h;
        if (c1441290nV62 != null) {
            final boolean z = this.s;
            C849740XEz c849740XEz2 = new C849740XEz();
            c1441290nV62.LIZJ = c849740XEz2;
            c849740XEz2.LLLLJI(C1441420nVJ.class, new C0XF0<C1441420nVJ, C1441440nVL>(z) { // from class: X.0nVK
                @Override // X.C0XF0
                public final void LJFF(RecyclerView.ViewHolder viewHolder) {
                    C1441440nVL holder = (C1441440nVL) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.a.setVisibility(8);
                    holder.a.stopAnimate();
                }

                @Override // X.C0XF0
                public final void LJI(RecyclerView.ViewHolder viewHolder) {
                    C1441440nVL holder = (C1441440nVL) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.a.setVisibility(8);
                    holder.a.stopAnimate();
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1441420nVJ item) {
                    C1441440nVL holder = (C1441440nVL) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    item.getClass();
                    holder.a.setVisibility(8);
                    holder.a.stopAnimate();
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aea, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1441440nVL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            });
            C849740XEz c849740XEz3 = c1441290nV62.LIZJ;
            if (c849740XEz3 != null) {
                c849740XEz3.LLLLJI(C1441340nVB.class, new C0XF0<C1441340nVB, C1366700lYn>(z) { // from class: X.0lYo
                    public final boolean b;

                    {
                        this.b = z;
                    }

                    @Override // X.C0XF0
                    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1441340nVB c1441340nVB) {
                        C1366700lYn holder = (C1366700lYn) viewHolder;
                        C1441340nVB item = c1441340nVB;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        holder.getClass();
                        holder.a.setText(item.LIZ);
                    }

                    @Override // X.C0XF0
                    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fc8, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new C1366700lYn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                    }
                });
            }
            C849740XEz c849740XEz4 = c1441290nV62.LIZJ;
            if (c849740XEz4 != null) {
                final ?? r0 = new InterfaceC1441390nVG() { // from class: X.0mdH
                    @Override // X.InterfaceC1441390nVG
                    public final void LIZ(String anchorId, long j, String str, ImageModel imageModel) {
                        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                        C1407910mdG c1407910mdG = new C1407910mdG();
                        c1407910mdG.LIZ = "setting";
                        c1407910mdG.LIZIZ = anchorId;
                        c1407910mdG.LIZJ = Long.valueOf(j);
                        c1407910mdG.LIZLLL = str;
                        c1407910mdG.LJ = imageModel;
                        NotificationSettingBottomDialog notificationSettingBottomDialogLIZ = c1407910mdG.LIZ();
                        C1441310nV8 c1441310nV8 = c1441290nV62.LIZ;
                        if (c1441310nV8 == null) {
                            c1441310nV8 = null;
                        }
                        notificationSettingBottomDialogLIZ.setCallBack(c1441310nV8);
                        C1408020mdR.LIZIZ(notificationSettingBottomDialogLIZ.getStatus(), notificationSettingBottomDialogLIZ.getAuchorId(), notificationSettingBottomDialogLIZ.getEnterFrom());
                        C1408020mdR.LJ(c1441290nV62.LIZLLL, notificationSettingBottomDialogLIZ);
                    }
                };
                c849740XEz4.LLLLJI(C1441380nVF.class, new C0XF0<C1441380nVF, C1441370nVE>(z, r0) { // from class: X.0nVD
                    public final boolean b;
                    public final InterfaceC1441390nVG c;

                    {
                        Intrinsics.checkNotNullParameter(r0, "callBack");
                        this.b = z;
                        this.c = r0;
                    }

                    @Override // X.C0XF0
                    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fc9, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        C1441370nVE c1441370nVE = new C1441370nVE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                        c1441370nVE.e = this.c;
                        return c1441370nVE;
                    }

                    @Override // X.C0XF0
                    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1441380nVF c1441380nVF) {
                        String str;
                        String strLIZJ;
                        int i;
                        int i2;
                        int i3;
                        C1441370nVE holder = (C1441370nVE) viewHolder;
                        C1441380nVF item = c1441380nVF;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        holder.getClass();
                        TextView textView14 = holder.c;
                        FollowInfo followInfoLIZIZ = item.LIZIZ();
                        Long lValueOf = null;
                        if (followInfoLIZIZ != null) {
                            str = followInfoLIZIZ.remarkName;
                        } else {
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            FollowInfo followInfoLIZIZ2 = item.LIZIZ();
                            if (followInfoLIZIZ2 != null) {
                                strLIZJ = followInfoLIZIZ2.remarkName;
                            } else {
                                strLIZJ = null;
                            }
                        } else {
                            strLIZJ = item.LIZJ();
                        }
                        textView14.setText(strLIZJ);
                        ImageModel imageModelLIZ = item.LIZ();
                        if (imageModelLIZ != null) {
                            HSImageView hSImageView = holder.b;
                            if (C671090QDw.LIZ.getValue().booleanValue()) {
                                ImageLoader.bindImage(hSImageView, imageModelLIZ, R.drawable.__res_0x7f086d28);
                            } else {
                                LiveImageUtils.LJIJJLI(hSImageView, imageModelLIZ, R.drawable.__res_0x7f086d28);
                            }
                        }
                        FollowInfo followInfoLIZIZ3 = item.LIZIZ();
                        if (followInfoLIZIZ3 != null) {
                            long pushStatus = followInfoLIZIZ3.getPushStatus();
                            if (pushStatus == 1) {
                                ImageView imageView6 = holder.d;
                                if (holder.a) {
                                    i3 = R.drawable.__res_0x7f086f7d;
                                } else {
                                    i3 = R.drawable.__res_0x7f086f7c;
                                }
                                imageView6.setImageResource(i3);
                            } else if (pushStatus == 2) {
                                ImageView imageView7 = holder.d;
                                if (holder.a) {
                                    i2 = R.drawable.__res_0x7f086f7b;
                                } else {
                                    i2 = R.drawable.__res_0x7f086f7a;
                                }
                                imageView7.setImageResource(i2);
                            } else if (pushStatus == 3) {
                                ImageView imageView8 = holder.d;
                                if (holder.a) {
                                    i = R.drawable.__res_0x7f086f7f;
                                } else {
                                    i = R.drawable.__res_0x7f086f7e;
                                }
                                imageView8.setImageResource(i);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS42S0200000_30(holder, item, 16));
                        FollowInfo followInfoLIZIZ4 = item.LIZIZ();
                        if (followInfoLIZIZ4 != null) {
                            lValueOf = Long.valueOf(followInfoLIZIZ4.getPushStatus());
                        }
                        C1408020mdR.LIZJ(lValueOf, false, item.LIZLLL(), "setting");
                    }
                });
            }
            c849740XEz = c1441290nV62.LIZJ;
        } else {
            c849740XEz = null;
        }
        this.g = c849740XEz;
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c849740XEz);
        }
        C1441290nV6 c1441290nV63 = this.h;
        if (c1441290nV63 != null) {
            c1441290nV63.LIZJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bd3, viewGroup, false);
    }
}
