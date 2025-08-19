package X;

import Y.AConsumerS122S0100000_35;
import Y.AOSubscribeS68S0400000_12;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ixigua.create.publish.video.coverpick.other.CategoryTabStrip;
import com.ixigua.create.publish.video.coverpick.other.FixedViewPager;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$ImageInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ixigua.xgmediachooser.chooser.NewXGMediaChooserFragment;
import com.ixigua.xgmediachooser.other.ActivityLifeCycleUtils;
import com.ixigua.xgmediachooser.other.BucketType;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0wAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774460wAT extends AbstractC1778210wGW implements WeakHandler.IHandler {
    public final WeakHandler j;
    public FixedViewPager k;
    public CategoryTabStrip l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC679930Qey f3738m;
    public VideoAttachment n;
    public long o;
    public C459820Htp p;
    public boolean q;
    public boolean r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC679930Qey f3739t;
    public boolean u;

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.u = false;
        wV();
    }

    public C1774460wAT() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "XGVideoCoverPickFragment_<init>_mHandler");
        this.j = weakHandler;
        this.p = new C459820Htp();
        this.r = true;
        this.s = 2560.0f;
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onStop() {
        C283440Ax1 c283440Ax1;
        super.onStop();
        if (this.u) {
            this.u = false;
            FixedViewPager fixedViewPager = this.k;
            if (fixedViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPager");
                fixedViewPager = null;
            }
            PagerAdapter adapter = fixedViewPager.getAdapter();
            if ((adapter instanceof C283440Ax1) && (c283440Ax1 = (C283440Ax1) adapter) != null && c283440Ax1.getCount() > 0 && !c283440Ax1.d.isEmpty()) {
                c283440Ax1.d.clear();
                c283440Ax1.e.clear();
                c283440Ax1.notifyDataSetChanged();
            }
        }
    }

    public final void wV() {
        C283440Ax1 c283440Ax1;
        FixedViewPager fixedViewPager = this.k;
        if (fixedViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPager");
            fixedViewPager = null;
        }
        PagerAdapter adapter = fixedViewPager.getAdapter();
        if ((adapter instanceof C283440Ax1) && (c283440Ax1 = (C283440Ax1) adapter) != null && c283440Ax1.getCount() <= 0) {
            c283440Ax1.LJJ(vV(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{getString(R.string.__res_0x7f11b961), getString(R.string.__res_0x7f11b90a)}));
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0wA7] */
    public final List<Fragment> vV() {
        String string;
        boolean z;
        final C1770180w3Z c1770180w3Z = new C1770180w3Z();
        Bundle bundle = new Bundle();
        bundle.putParcelable("cover_pick_param_attach", this.n);
        bundle.putLong("upload_video_task_id", this.o);
        c1770180w3Z.setArguments(bundle);
        c1770180w3Z.j = new InterfaceC2150508Nw() { // from class: X.0wA6
            /* JADX WARN: Type inference failed for: r1v2, types: [X.0PHJ] */
            @Override // X.InterfaceC2150508Nw
            public final void onResult(int i, Object obj) {
                if (this.LIZ.k == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                    if (Unit.INSTANCE == null) {
                        return;
                    }
                }
                C1774460wAT c1774460wAT = this.LIZ;
                FragmentActivity activity = c1774460wAT.getActivity();
                Intrinsics.checkNotNull(activity);
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1016, new CreativeStyleProgressBuilder());
                interfaceC679930QeyLIZ.show();
                c1774460wAT.f3738m = interfaceC679930QeyLIZ;
                if (c1770180w3Z instanceof InterfaceC1770420w3x) {
                    C1770180w3Z c1770180w3Z2 = c1770180w3Z;
                    WeakHandler handler = this.LIZ.j;
                    c1770180w3Z2.getClass();
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    if (c1770180w3Z2.k != null) {
                        final ALambdaS508S0200000_35 aLambdaS508S0200000_35 = new ALambdaS508S0200000_35(c1770180w3Z2, handler, 23);
                        final ?? r1 = new Object(new WeakReference(c1770180w3Z2)) { // from class: X.0PHJ
                            {
                                Intrinsics.checkNotNullParameter(weakRef, "weakRef");
                            }
                        };
                        new ThreadPlus() { // from class: X.0w48
                            public CallbackRunnable _d_p;

                            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                            public final void run() {
                                aLambdaS508S0200000_35.invoke(r1);
                            }
                        }.start();
                    }
                }
            }
        };
        NewXGMediaChooserFragment newXGMediaChooserFragment = new NewXGMediaChooserFragment();
        C1774490wAW c1774490wAW = new C1774490wAW();
        c1774490wAW.LIZ.LIZLLL = false;
        BucketType mediaType = BucketType.IMAGE;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        GalleryRequest galleryRequest = c1774490wAW.LIZ;
        galleryRequest.getClass();
        galleryRequest.LIZJ = mediaType;
        GalleryRequest galleryRequest2 = c1774490wAW.LIZ;
        galleryRequest2.LJFF = 1;
        C1774500wAX.LIZ = galleryRequest2;
        Bundle bundle2 = new Bundle();
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundle2.putAll(arguments);
        }
        Bundle arguments2 = getArguments();
        String strOptString = "";
        if (arguments2 == null || (string = arguments2.getString("video_from_log_extra")) == null) {
            string = "";
        }
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                strOptString = new JSONObject(string).optString("tab_name");
            } catch (Exception unused) {
            }
            bundle2.putString("source", strOptString);
        }
        bundle2.putString("hideMaterial", "true");
        bundle2.putString("enter_from", "video_edit_page");
        bundle2.putString("element_from", "click_edit_my_video_cover");
        if (newXGMediaChooserFragment.getArguments() == null) {
            newXGMediaChooserFragment.setArguments(bundle2);
        } else {
            Bundle arguments3 = newXGMediaChooserFragment.getArguments();
            if (arguments3 != null) {
                arguments3.putAll(bundle2);
            }
        }
        final ?? r2 = new InterfaceC2150508Nw() { // from class: X.0wA7
            @Override // X.InterfaceC2150508Nw
            public final void onResult(int i, Object obj) {
                Uri path;
                if (!this.LIZ.d) {
                    return;
                }
                if (obj instanceof InterfaceC1774250wA8) {
                    path = ((InterfaceC1774250wA8) obj).getPath();
                } else {
                    if (obj instanceof Uri) {
                        path = (Uri) obj;
                    }
                    Message messageObtainMessage = this.LIZ.j.obtainMessage(4, null);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    this.LIZ.j.sendMessage(messageObtainMessage);
                }
                if (path != null) {
                    Observable.create(new AOSubscribeS68S0400000_12(path, new Ref.IntRef(), new Ref.IntRef(), this.LIZ, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(this.LIZ, obj, 21), 13), new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(this.LIZ, obj, 22), 13));
                    return;
                }
                Message messageObtainMessage2 = this.LIZ.j.obtainMessage(4, null);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
                this.LIZ.j.sendMessage(messageObtainMessage2);
            }
        };
        GalleryRequest galleryRequest3 = C1774500wAX.LIZ;
        if (galleryRequest3 != null) {
            galleryRequest3.LIZIZ = new C0LWE() { // from class: X.0wAV
                @Override // X.C0LWE
                public final void LIZ(Object obj, final FragmentActivity fragmentActivity) {
                    final Uri imagePath;
                    List list = (List) obj;
                    Intrinsics.checkNotNull(list);
                    AlbumInfoSet$MediaInfo albumInfoSet$MediaInfo = (AlbumInfoSet$MediaInfo) CollectionsKt___CollectionsKt.firstOrNull(list);
                    if ((albumInfoSet$MediaInfo instanceof AlbumInfoSet$ImageInfo) && (imagePath = ((AlbumInfoSet$ImageInfo) albumInfoSet$MediaInfo).getImagePath()) != null) {
                        r2.onResult(1, new InterfaceC1774250wA8() { // from class: com.ixigua.create.publish.video.coverpick.XGVideoCoverPickFragment$setMediaChooserSingleTapCover$1$1$1
                            @Override // X.InterfaceC1774250wA8
                            public final void onFail() {
                            }

                            @Override // X.InterfaceC1774250wA8
                            public final Uri getPath() {
                                return imagePath;
                            }

                            @Override // X.InterfaceC1774250wA8
                            public final void onSuccess() {
                                final Activity activity = fragmentActivity;
                                if (activity != null) {
                                    final ActivityLifeCycleUtils.ActivityState state = ActivityLifeCycleUtils.ActivityState.STOPED;
                                    final ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(activity, 202);
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    activity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0wAa
                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            Intrinsics.checkNotNullParameter(p1, "p1");
                                        }

                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivityDestroyed(Activity p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            if (Intrinsics.areEqual(activity, p0) && state == ActivityLifeCycleUtils.ActivityState.DESTORYED) {
                                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                                aLambdaS866S0100000_35.invoke();
                                            }
                                        }

                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivityPaused(Activity p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            if (Intrinsics.areEqual(activity, p0) && state == ActivityLifeCycleUtils.ActivityState.PAUSED) {
                                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                                aLambdaS866S0100000_35.invoke();
                                            }
                                        }

                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivityResumed(Activity p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            if (Intrinsics.areEqual(activity, p0) && state == ActivityLifeCycleUtils.ActivityState.RESUMED) {
                                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                                aLambdaS866S0100000_35.invoke();
                                            }
                                        }

                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivityStarted(Activity p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            if (Intrinsics.areEqual(activity, p0) && state == ActivityLifeCycleUtils.ActivityState.STARTED) {
                                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                                aLambdaS866S0100000_35.invoke();
                                            }
                                        }

                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivityStopped(Activity p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            if (Intrinsics.areEqual(activity, p0) && state == ActivityLifeCycleUtils.ActivityState.STOPED) {
                                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                                aLambdaS866S0100000_35.invoke();
                                            }
                                        }

                                        @Override // android.app.Application.ActivityLifecycleCallbacks
                                        public final void onActivityCreated(Activity p0, Bundle bundle3) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            if (Intrinsics.areEqual(activity, p0) && state == ActivityLifeCycleUtils.ActivityState.CREATED) {
                                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                                aLambdaS866S0100000_35.invoke();
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
            };
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1778210wGW[]{c1770180w3Z, newXGMediaChooserFragment});
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        FragmentActivity activity;
        VideoAttachment videoAttachment;
        if (message == null || (activity = getActivity()) == null || (videoAttachment = this.n) == null) {
            return;
        }
        InterfaceC679930Qey interfaceC679930Qey = this.f3738m;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        int i = message.what;
        if (i == 1) {
            Object obj = message.obj;
            if (obj instanceof Integer) {
                this.r = true;
                Uri uri = videoAttachment.i;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                videoAttachment.j = ((Integer) obj).intValue();
                if (this.p == null) {
                    this.p = new C459820Htp();
                }
                if (!C1774540wAb.LIZIZ(this, this.p, uri, this.q, this.o, videoAttachment.v)) {
                    CreativeStyleToastFactory.LJ(activity, R.string.__res_0x7f11b933, CreativeStyleToastFactory.ToastScene.PUBLISH);
                    return;
                } else {
                    this.u = true;
                    return;
                }
            }
            return;
        }
        if (i == 2) {
            this.r = true;
            activity.finish();
            return;
        }
        if (i == 3) {
            Object obj2 = message.obj;
            if (!(obj2 instanceof Uri)) {
                return;
            }
            this.r = false;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.net.Uri");
            Uri uri2 = (Uri) obj2;
            if (this.p == null) {
                this.p = new C459820Htp();
            }
            if (!C1774540wAb.LIZIZ(this, this.p, uri2, this.q, this.o, videoAttachment.v)) {
                CreativeStyleToastFactory.LJ(activity, R.string.__res_0x7f11b933, CreativeStyleToastFactory.ToastScene.PUBLISH);
                return;
            } else {
                this.u = true;
                return;
            }
        }
        if (i != 4) {
            return;
        }
        this.r = false;
        CreativeStyleToastFactory.LJ(activity, R.string.__res_0x7f11b934, CreativeStyleToastFactory.ToastScene.PUBLISH);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            this.n = (VideoAttachment) arguments.getParcelable("video_attachment");
            this.q = arguments.getBoolean("video_is_landscape", false);
            Intrinsics.checkNotNullExpressionValue(arguments.getString("video_id", ""), "getString(...)");
            this.o = arguments.getLong("upload_video_task_id", 0L);
            C459820Htp c459820Htp = this.p;
            if (c459820Htp != null) {
                c459820Htp.LIZ();
            }
            if (this.n != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4jl_res_0x7f0ac62c);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                CategoryTabStrip categoryTabStrip = (CategoryTabStrip) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.l = categoryTabStrip;
                FixedViewPager fixedViewPager = null;
                if (categoryTabStrip == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabStrip");
                    categoryTabStrip = null;
                }
                categoryTabStrip.setStyle(CategoryTabStrip.Style.XiGuaVideoPickCover);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zu__res_0x7f0aa86e);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.k = (FixedViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                final C283440Ax1 c283440Ax1 = new C283440Ax1(childFragmentManager);
                c283440Ax1.LJJ(vV(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{getString(R.string.__res_0x7f11b961), getString(R.string.__res_0x7f11b90a)}));
                FixedViewPager fixedViewPager2 = this.k;
                if (fixedViewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                    fixedViewPager2 = null;
                }
                fixedViewPager2.setAdapter(c283440Ax1);
                FixedViewPager fixedViewPager3 = this.k;
                if (fixedViewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                    fixedViewPager3 = null;
                }
                fixedViewPager3.setSlideable(false);
                FixedViewPager fixedViewPager4 = this.k;
                if (fixedViewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                    fixedViewPager4 = null;
                }
                fixedViewPager4.setHasAnimation(false);
                FixedViewPager fixedViewPager5 = this.k;
                if (fixedViewPager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                    fixedViewPager5 = null;
                }
                VideoAttachment videoAttachment = this.n;
                if (videoAttachment != null && (!StringUtils.isEmpty(videoAttachment.e) || C1774540wAb.LIZ(C2317371Fga.LIZ, this.n))) {
                    i = 1;
                }
                fixedViewPager5.setCurrentItem(i ^ 1);
                CategoryTabStrip categoryTabStrip2 = this.l;
                if (categoryTabStrip2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabStrip");
                    categoryTabStrip2 = null;
                }
                categoryTabStrip2.setOnTabClickListener(new C0BIG() { // from class: X.0wAU
                    @Override // X.C0BIG
                    public final void LIZ() {
                    }

                    @Override // X.C0BIG
                    public final void LIZIZ(int i2) throws Resources.NotFoundException {
                        if (i2 >= c283440Ax1.getCount()) {
                            return;
                        }
                        FixedViewPager fixedViewPager6 = this.k;
                        if (fixedViewPager6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPager");
                            fixedViewPager6 = null;
                        }
                        fixedViewPager6.setCurrentItem(i2);
                    }
                });
                CategoryTabStrip categoryTabStrip3 = this.l;
                if (categoryTabStrip3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabStrip");
                    categoryTabStrip3 = null;
                }
                FixedViewPager fixedViewPager6 = this.k;
                if (fixedViewPager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                    fixedViewPager6 = null;
                }
                categoryTabStrip3.setViewPager(fixedViewPager6);
                FixedViewPager fixedViewPager7 = this.k;
                if (fixedViewPager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                } else {
                    fixedViewPager = fixedViewPager7;
                }
                fixedViewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0wAY
                    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i2) {
                    }
                });
                return;
            }
        }
        finishActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d450d, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        VideoAttachment videoAttachment;
        C459820Htp c459820Htp;
        String stringExtra;
        Integer numValueOf;
        String str;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        FragmentActivity activity = getActivity();
        if (activity != null && (videoAttachment = this.n) != null && 1001 == i && i2 == -1 && (c459820Htp = this.p) != null) {
            File file = c459820Htp.LIZ;
            if (file != null && file.exists() && file.length() > 0) {
                Intent intent2 = new Intent();
                intent2.putExtra("cover_pick_path", Uri.fromFile(file));
                intent2.putExtra("cover_pick_path_abs", file.getPath());
                intent2.putExtra("cover_pick_video_height", videoAttachment.f8207m);
                intent2.putExtra("cover_pick_video_width", videoAttachment.l);
                intent2.putExtra("cover_timestamp", videoAttachment.j);
                intent2.putExtra("cover_pick_from_video_cut_page", this.r);
                FixedViewPager fixedViewPager = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("cover_after_edit_project_id");
                } else {
                    stringExtra = null;
                }
                intent2.putExtra("cover_after_edit_project_id", stringExtra);
                boolean booleanExtra = false;
                if (intent != null) {
                    numValueOf = Integer.valueOf(intent.getIntExtra("is_cover_cut", 0));
                } else {
                    numValueOf = null;
                }
                intent2.putExtra("is_cover_cut", numValueOf);
                FixedViewPager fixedViewPager2 = this.k;
                if (fixedViewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPager");
                } else {
                    fixedViewPager = fixedViewPager2;
                }
                if (fixedViewPager.getCurrentItem() == 0) {
                    str = "selected";
                } else {
                    str = "upload";
                }
                intent2.putExtra("cover_type", str);
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("cover_has_modified", false);
                }
                intent2.putExtra("cover_has_modified", booleanExtra);
                activity.setResult(-1, intent2);
                activity.finish();
            } else {
                CreativeStyleToastFactory.LJ(activity, R.string.__res_0x7f11b933, CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && !activity2.isFinishing()) {
            wV();
        }
        SceneContextTracker.pop(zPush);
    }
}
