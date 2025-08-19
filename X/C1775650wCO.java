package X;

import Y.AObjectS172S0100000_35;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ixigua.xgmediachooser.chooser.NewXGMediaChooserFragment;
import com.ixigua.xgmediachooser.other.BucketType;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775650wCO extends AbstractC1778210wGW {
    public C1775630wCM j;
    public GalleryRequest k;
    public C1775630wCM l;

    /* renamed from: m, reason: collision with root package name */
    public ViewPager f3743m;
    public View n;
    public final C1775670wCQ o = new AbstractViewOnClickListenerC680810QgO() { // from class: X.0wCQ
        @Override // X.AbstractViewOnClickListenerC680810QgO
        public final void LIZ(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            C1775650wCO c1775650wCO = this.e;
            c1775650wCO.getClass();
            int id = v.getId();
            View view = c1775650wCO.n;
            if (view != null && id == view.getId()) {
                c1775650wCO.finishActivity();
            }
        }
    };
    public C1775720wCV p;
    public final C1775790wCc q;
    public final C1775790wCc r;
    public final C1775790wCc s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<C1775790wCc> f3744t;
    public final C1775620wCL u;

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wCQ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wCL] */
    public C1775650wCO() {
        C1775790wCc c1775790wCc = new C1775790wCc();
        BucketType bucketType = BucketType.MEDIA_ALL;
        Intrinsics.checkNotNullParameter(bucketType, "<set-?>");
        c1775790wCc.j = bucketType;
        this.q = c1775790wCc;
        C1775790wCc c1775790wCc2 = new C1775790wCc();
        BucketType bucketType2 = BucketType.VIDEO;
        Intrinsics.checkNotNullParameter(bucketType2, "<set-?>");
        c1775790wCc2.j = bucketType2;
        this.r = c1775790wCc2;
        C1775790wCc c1775790wCc3 = new C1775790wCc();
        BucketType bucketType3 = BucketType.IMAGE;
        Intrinsics.checkNotNullParameter(bucketType3, "<set-?>");
        c1775790wCc3.j = bucketType3;
        this.s = c1775790wCc3;
        this.f3744t = new ArrayList<>();
        this.u = new InterfaceC1775710wCU() { // from class: X.0wCL
            @Override // X.InterfaceC1775710wCU
            public final void LIZ(AlbumInfoSet$MediaInfo media) {
                Intrinsics.checkNotNullParameter(media, "media");
                C1775630wCM c1775630wCM = this.LIZ.l;
                if (c1775630wCM != null) {
                    ((ArrayList) c1775630wCM.h).remove(media);
                    c1775630wCM.i.setValue(c1775630wCM.h);
                }
            }

            @Override // X.InterfaceC1775710wCU
            public final void LIZIZ(AlbumInfoSet$MediaInfo media) {
                NewXGMediaChooserFragment newXGMediaChooserFragment;
                Intrinsics.checkNotNullParameter(media, "media");
                C1775630wCM c1775630wCM = this.LIZ.l;
                if (c1775630wCM != null) {
                    List<AlbumInfoSet$MediaInfo> list = c1775630wCM.h;
                    if (media.getDecodeStatus() == 0) {
                        UIUtils.displayToast(c1775630wCM.getActivity(), "文件解码中");
                        return;
                    }
                    if (C1775600wCJ.LIZLLL(media) && media.getDecodeStatus() != -1) {
                        if (((ArrayList) list).size() >= c1775630wCM.n.LJFF) {
                            UIUtils.displayToast(c1775630wCM.getActivity(), "本次素材选择数量已达到最大值");
                            return;
                        }
                        FragmentActivity activity = c1775630wCM.getActivity();
                        if (activity == null) {
                            return;
                        }
                        if (!c1775630wCM.n.LIZLLL) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(media);
                            C0LWE<List<VideoAttachment>, Activity> c0lwe = c1775630wCM.n.LIZ;
                            if (c0lwe != null && (media instanceof AlbumInfoSet$VideoInfo)) {
                                AlbumInfoSet$VideoInfo videoInfo = (AlbumInfoSet$VideoInfo) media;
                                Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
                                try {
                                    VideoAttachment videoAttachmentAl1 = C1775630wCM.al1(videoInfo);
                                    if (videoAttachmentAl1 != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(videoAttachmentAl1);
                                        c0lwe.LIZ(arrayList2, activity);
                                        if (activity.isFinishing() || (newXGMediaChooserFragment = c1775630wCM.b) == null) {
                                            return;
                                        }
                                        newXGMediaChooserFragment.finishActivity();
                                        return;
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            C0LWE<List<AlbumInfoSet$MediaInfo>, Activity> c0lwe2 = c1775630wCM.n.LIZIZ;
                            if (c0lwe2 == null) {
                                return;
                            }
                            c0lwe2.LIZ(arrayList, activity);
                            return;
                        }
                        ((ArrayList) c1775630wCM.h).add(media);
                        c1775630wCM.i.setValue(c1775630wCM.h);
                        return;
                    }
                    UIUtils.displayToast(c1775630wCM.getActivity(), "文件被损坏，无法选中");
                }
            }
        };
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewModelProviders.of(this);
        this.l = this.j;
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        BucketType bucketType;
        int i;
        ViewPager viewPager;
        BucketType bucketType2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f3743m = (ViewPager) findViewById(R.id._5bg_res_0x7f0acb36);
        this.n = findViewById(R.id.qo6);
        ViewPager viewPager2 = this.f3743m;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.p);
        }
        ViewPager viewPager3 = this.f3743m;
        if (viewPager3 != null) {
            viewPager3.setOffscreenPageLimit(5);
        }
        GalleryRequest galleryRequest = this.k;
        if (galleryRequest != null) {
            bucketType = galleryRequest.LIZJ;
        } else {
            bucketType = null;
        }
        int i2 = -1;
        if (bucketType == null) {
            i = -1;
        } else {
            i = C542780LAj.LIZ[bucketType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.f3744t.add(this.s);
                }
            } else {
                this.f3744t.add(this.r);
            }
        } else {
            ArrayList<C1775790wCc> arrayList = this.f3744t;
            arrayList.add(this.q);
            arrayList.add(this.r);
            arrayList.add(this.s);
        }
        Iterator<C1775790wCc> it = this.f3744t.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        C1775720wCV c1775720wCV = this.p;
        if (c1775720wCV != null) {
            ArrayList<C1775790wCc> adapters = this.f3744t;
            Intrinsics.checkNotNullParameter(adapters, "adapters");
            ((ArrayList) c1775720wCV.b).clear();
            ((ArrayList) c1775720wCV.b).addAll(adapters);
            c1775720wCV.notifyDataSetChanged();
        }
        View view2 = this.n;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this.o);
        }
        this.q.LLLLIL(this.u);
        this.r.LLLLIL(this.u);
        this.s.LLLLIL(this.u);
        ViewPager viewPager4 = this.f3743m;
        if (viewPager4 != null) {
            viewPager4.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0wCS
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i3, float f, int i4) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i3) {
                }
            });
        }
        C1775630wCM c1775630wCM = this.l;
        if (c1775630wCM != null) {
            c1775630wCM.g.observe(getViewLifecycleOwner(), new AObjectS172S0100000_35(this, 2));
            c1775630wCM.j.observe(getViewLifecycleOwner(), new AObjectS172S0100000_35(this, 3));
        }
        Iterator<C1775790wCc> it2 = this.f3744t.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            BucketType bucketType3 = it2.next().j;
            GalleryRequest galleryRequest2 = this.k;
            if (galleryRequest2 != null) {
                bucketType2 = galleryRequest2.LJI;
            } else {
                bucketType2 = null;
            }
            if (bucketType3 == bucketType2) {
                i2 = i3;
                break;
            }
            i3++;
        }
        C1775720wCV c1775720wCV2 = this.p;
        if (c1775720wCV2 != null && i2 >= 0 && i2 < c1775720wCV2.getCount() && (viewPager = this.f3743m) != null) {
            viewPager.setCurrentItem(i2, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d4512, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        FragmentActivity activity;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C1775630wCM c1775630wCM = this.l;
        if (c1775630wCM != null && (activity = c1775630wCM.getActivity()) != null) {
            c1775630wCM.n.LJ.invoke(activity, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
