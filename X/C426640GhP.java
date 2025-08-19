package X;

import Y.AActionS409S0200000_9;
import Y.AActionS575S0100000_9;
import Y.ACListenerS101S0300000_9;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS177S0000000_9;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStruct;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.DraftItemView;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.mention.ExpandableMentionTextView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.ugc.aweme.live.LiveModel;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426640GhP extends AbstractC425960GgJ<AwemeDraft> implements InterfaceC415940GCn<AwemeDraft> {
    @Override // X.InterfaceC415940GCn
    public final void Lw() {
    }

    @Override // X.AbstractC1367260lZh
    public final List<AwemeDraft> getData() {
        return this.f3277m;
    }

    public final boolean LLLLLL() {
        for (T t2 : this.f3277m) {
            if (t2 != null && t2.LLJL()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC415940GCn
    public final void Y2(int i) {
        throw null;
    }

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        return ((AwemeDraft) this.f3277m.get(i)).LLIIIZ();
    }

    public static void LLLLLILLIL(AwemeDraft awemeDraft) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[deleteDraft]: creation id = ");
        sb.append(awemeDraft.LJJIII());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        DraftServiceOld.LIZ.LIZJ(awemeDraft, "user_click", false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x014e, code lost:
    
        if (((com.ss.android.ugc.aweme.draft.model.AwemeDraft) r9.f3277m.get(r1)).LLJJJJ() != false) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLJIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft r10) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C426640GhP.LLLLLJIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
    }

    @Override // X.InterfaceC415940GCn
    public final void eE(BriefAwemeDraft briefAwemeDraft, boolean z) {
        throw null;
    }

    @Override // X.InterfaceC415940GCn
    public final void px(int i, AwemeDraft awemeDraft) {
        throw null;
    }

    @Override // X.InterfaceC415940GCn
    public final /* bridge */ /* synthetic */ void aQ(View view, AwemeDraft awemeDraft) {
        LLLLLLJ(view, awemeDraft);
        throw null;
    }

    public final void LLLLLJLJLL(AwemeDraft awemeDraft, DialogInterface dialogInterface) {
        Completable completableObserveOn = Completable.fromAction(new AActionS409S0200000_9(this, awemeDraft, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Objects.requireNonNull(dialogInterface);
        completableObserveOn.doFinally(new AActionS575S0100000_9(dialogInterface, 8)).subscribe(new AActionS409S0200000_9(this, awemeDraft, 1), new AConsumerS177S0000000_9(0));
    }

    public final void LLLLLLJ(View view, AwemeDraft awemeDraft) {
        C426730GhY c426730GhY = new C426730GhY(view.getContext());
        c426730GhY.LIZ.setItems(new String[]{view.getContext().getResources().getString(R.string.__res_0x7f11079e)}, new ACListenerS101S0300000_9(this, awemeDraft, view, 7));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(c426730GhY.LIZ);
        throw null;
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        switch (i) {
            case 1:
                return new C426270Ggo(false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1de6, viewGroup, false));
            case 2:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1de3, viewGroup, false);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0GhW
                };
            case 3:
                return new C426690GhU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1df0, viewGroup, false));
            case 4:
                return new C426650GhQ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1de5, viewGroup, false));
            case 5:
                return new C426270Ggo(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1de6, viewGroup, false));
            case 6:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1ded, viewGroup, false);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0GhX
                };
            default:
                return new C426610GhM(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1de0, viewGroup, false), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [X.0GhZ] */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.0GhZ] */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strRelease;
        int i2;
        String string = "";
        String nickname = null;
        ArrayList arrayListNewArrayList = null;
        boolean z = false;
        ?? r13 = 0;
        if (viewHolder instanceof C426610GhM) {
            final C426610GhM c426610GhM = (C426610GhM) viewHolder;
            c426610GhM.n = false;
            c426610GhM.o = false;
            final AwemeDraft awemeDraft = (AwemeDraft) this.f3277m.get(i);
            if (awemeDraft != null) {
                c426610GhM.a = awemeDraft;
                if (c426610GhM.n) {
                    DraftItemView draftItemView = c426610GhM.k;
                    if (!draftItemView.d) {
                        draftItemView.d = true;
                        draftItemView.a.startScroll(0, 0, -draftItemView.c, 0, 250);
                        InterfaceC426630GhO interfaceC426630GhO = draftItemView.e;
                        if (interfaceC426630GhO != null) {
                            ((C426620GhN) interfaceC426630GhO).LIZ(draftItemView.c, draftItemView.d);
                        }
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c426610GhM.i, "alpha", 0.0f);
                    objectAnimatorOfFloat.setDuration(250L).setInterpolator(new C1773990w9i());
                    objectAnimatorOfFloat.start();
                } else {
                    DraftItemView draftItemView2 = c426610GhM.k;
                    if (draftItemView2.d) {
                        draftItemView2.d = false;
                        Scroller scroller = draftItemView2.a;
                        int i3 = draftItemView2.c;
                        boolean z2 = false;
                        scroller.startScroll(-i3, 0, i3, 0, 250);
                        InterfaceC426630GhO interfaceC426630GhO2 = draftItemView2.e;
                        z = z2;
                        if (interfaceC426630GhO2 != null) {
                            ((C426620GhN) interfaceC426630GhO2).LIZ(draftItemView2.c, draftItemView2.d);
                            z = z2;
                        }
                    }
                    ImageView imageView = c426610GhM.i;
                    float[] fArr = new float[1];
                    fArr[z ? 1 : 0] = 1.0f;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "alpha", fArr);
                    objectAnimatorOfFloat2.setDuration(250L).setInterpolator(new C1773990w9i());
                    objectAnimatorOfFloat2.start();
                    c426610GhM.a.LJI(z);
                    r13 = z;
                }
                if (c426610GhM.o) {
                    c426610GhM.d.setText(C19781212Kx.LIZ(awemeDraft.LIZJ()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(c426610GhM.j, null);
                c426610GhM.j.setChecked(c426610GhM.a.LJFF());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(c426610GhM.j, new CompoundButton.OnCheckedChangeListener() { // from class: X.0GgE
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        C426610GhM c426610GhM2 = c426610GhM;
                        c426610GhM2.a.LJI(z3);
                        c426610GhM2.p.eE(c426610GhM2.a, z3);
                    }
                });
                SimpleDraweeView simpleDraweeView = c426610GhM.g;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setTag(awemeDraft.LJJIJIIJI());
                    c426610GhM.g.setImageResource(R.drawable.__res_0x7f08309c);
                    AwemeDraftExtension.LJJIFFI((AwemeDraft) c426610GhM.a, new InterfaceC750720TQd() { // from class: X.0z4F
                        @Override // X.InterfaceC750720TQd
                        public final void onGetVideoCoverFailed(int i4) {
                            c426610GhM.g.setImageResource(R.drawable.__res_0x7f08309c);
                        }

                        @Override // X.InterfaceC750720TQd
                        public final void LIZIZ(C427880GjP c427880GjP) {
                            if (!c426610GhM.g.getTag().equals(awemeDraft.LJJIJIIJI())) {
                                return;
                            }
                            if (!TextUtils.isEmpty(c427880GjP.LIZ)) {
                                SimpleDraweeView simpleDraweeView2 = c426610GhM.g;
                                String string2 = Uri.fromFile(new File(c427880GjP.LIZ)).toString();
                                int i4 = c426610GhM.h;
                                AVFrescoHelper.bindImage(simpleDraweeView2, string2, i4, i4);
                                return;
                            }
                            Bitmap bitmap = c427880GjP.LIZIZ;
                            if (bitmap == null || bitmap.isRecycled()) {
                                return;
                            }
                            SimpleDraweeView simpleDraweeView3 = c426610GhM.g;
                            if (!bitmap.isRecycled()) {
                                try {
                                    simpleDraweeView3.setImageBitmap(bitmap);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ada.vie.awe126", "sebitsaf1", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            CloseableReference<CloseableImage> closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(bitmap, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
                            String strLJJIJIIJI = ((AwemeDraft) c426610GhM.a).LJJIJIIJI();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file://");
                            sb.append(strLJJIJIIJI);
                            Fresco.getImagePipelineFactory().getBitmapMemoryCache().cache(DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(ImageRequest.fromUri(StringBuilderCache.release(sb)), null), closeableReferenceOf);
                            C426610GhM c426610GhM2 = c426610GhM;
                            CloseableReference<CloseableImage> closeableReferencePut = c426610GhM2.s.put(c426610GhM2.g, closeableReferenceOf.m680clone());
                            if (closeableReferencePut == null) {
                                return;
                            }
                            CloseableReference.closeSafely(closeableReferencePut);
                        }
                    }, r13);
                }
                if (!C2268221DjV.LIZ().getAccountService().isChildrenMode()) {
                    c426610GhM.b.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c426610GhM.q.getResources(), R.color.__res_0x7f061bfa));
                } else {
                    c426610GhM.b.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c426610GhM.q.getResources(), R.color.TextPrimary));
                }
                String strLLIIIL = awemeDraft.LLIIIL();
                if (StringUtils.isEmpty(strLLIIIL)) {
                    c426610GhM.b.setText(c426610GhM.q.getText(R.string.__res_0x7f112687));
                    c426610GhM.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c426610GhM.q.getResources(), R.color.__res_0x7f0616f2));
                } else {
                    c426610GhM.b.setText(strLLIIIL);
                    if (awemeDraft.LLIIII() != null) {
                        c426610GhM.b.LJIL(awemeDraft.LLIIII(), new Object() { // from class: X.0GhZ
                        });
                    } else if (awemeDraft.LJIIZILJ().LJ() != null) {
                        ExpandableMentionTextView expandableMentionTextView = c426610GhM.b;
                        List<AVTextExtraStruct> listLJ = awemeDraft.LJIIZILJ().LJ();
                        if (listLJ != null) {
                            arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(listLJ, new C1HDG()));
                        }
                        expandableMentionTextView.LJIL(arrayListNewArrayList, new Object() { // from class: X.0GhZ
                        });
                    }
                    c426610GhM.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c426610GhM.q.getResources(), R.color.__res_0x7f0616ee));
                }
                if (Boolean.valueOf(awemeDraft.LJJJJI().LJJLI()).booleanValue()) {
                    c426610GhM.y.setVisibility(r13);
                } else {
                    c426610GhM.y.setVisibility(8);
                }
                List<AVChallenge> listLJIJJLI = awemeDraft.LJIJJLI();
                StringBuilder sb = new StringBuilder();
                if (listLJIJJLI != null && listLJIJJLI.size() > 0) {
                    Iterator<AVChallenge> it = listLJIJJLI.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        AVChallenge next = it.next();
                        if (next.getChallengeName() == null) {
                            sb = new StringBuilder();
                            break;
                        } else {
                            sb.append(next.getChallengeName());
                            sb.append(" ");
                        }
                    }
                }
                String string2 = sb.toString();
                if (StringUtils.isEmpty(string2)) {
                    c426610GhM.e.setText(R.string.__res_0x7f112660);
                    c426610GhM.f.setImageResource(R.drawable.__res_0x7f08274e);
                    c426610GhM.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c426610GhM.q.getResources(), R.color.__res_0x7f061724));
                } else {
                    c426610GhM.e.setText(string2);
                    c426610GhM.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c426610GhM.q.getResources(), R.color.__res_0x7f061bb1));
                    c426610GhM.f.setImageResource(R.drawable.__res_0x7f082749);
                }
                c426610GhM.e.setVisibility(8);
                c426610GhM.f.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = c426610GhM.l.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c426610GhM.f1576m.getLayoutParams();
                int iDip2Px = (int) UIUtils.dip2Px(c426610GhM.q, 8.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(c426610GhM.q, 12.0f);
                int iDip2Px3 = (int) UIUtils.dip2Px(c426610GhM.q, 16.0f);
                int iDip2Px4 = (int) UIUtils.dip2Px(c426610GhM.q, 96.0f);
                int i4 = C426660GhR.LIZ[awemeDraft.LJIJ().ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            c426610GhM.f1576m.setBackgroundResource(R.drawable.__res_0x7f084138);
                            layoutParams.height = r13;
                            marginLayoutParams.height = iDip2Px4 - iDip2Px3;
                            marginLayoutParams.bottomMargin = r13;
                        }
                    } else {
                        c426610GhM.f1576m.setBackgroundResource(R.drawable.__res_0x7f084137);
                        layoutParams.height = iDip2Px3;
                        marginLayoutParams.height = iDip2Px4;
                        marginLayoutParams.bottomMargin = iDip2Px2;
                    }
                } else {
                    c426610GhM.f1576m.setBackgroundResource(R.drawable.__res_0x7f084135);
                    layoutParams.height = iDip2Px3;
                    marginLayoutParams.height = iDip2Px4;
                    marginLayoutParams.bottomMargin = iDip2Px;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c426610GhM.l, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c426610GhM.f1576m, marginLayoutParams);
                TextView textView = c426610GhM.f1577t;
                long jLIZLLL = awemeDraft.LIZLLL();
                if (jLIZLLL > 0) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(jLIZLLL);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    if (DateFormat.format("yyyy-MM-dd", calendar2).toString().equals(DateFormat.format("yyyy-MM-dd", calendar).toString())) {
                        string = DateFormat.format("HH:mm", calendar).toString();
                    } else {
                        string = DateFormat.format("MM-dd HH:mm", calendar).toString();
                    }
                }
                textView.setText(string);
                if (awemeDraft.LLILZLL()) {
                    c426610GhM.u.setVisibility(r13);
                    c426610GhM.v.setVisibility(r13);
                    c426610GhM.w.setVisibility(r13);
                    c426610GhM.i.setVisibility(4);
                } else {
                    c426610GhM.u.setVisibility(4);
                    c426610GhM.v.setVisibility(4);
                    c426610GhM.w.setVisibility(4);
                    ImageView imageView2 = c426610GhM.i;
                    if (c426610GhM.n) {
                        i2 = 4;
                    } else {
                        i2 = 0;
                    }
                    imageView2.setVisibility(i2);
                }
                if (!awemeDraft.LLJILJILJ() && awemeDraft.LJJIJIL() != 1038) {
                    c426610GhM.x.setVisibility(4);
                    return;
                }
                c426610GhM.u.setVisibility(4);
                c426610GhM.i.setVisibility(4);
                c426610GhM.x.setVisibility(r13);
                if (awemeDraft.LJJIJIL() != 1038) {
                    return;
                }
                c426610GhM.x.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.__res_0x7f081e70, (int) r13, (int) r13, (int) r13);
                return;
            }
            return;
        }
        if (viewHolder instanceof C426270Ggo) {
            C426270Ggo c426270Ggo = (C426270Ggo) viewHolder;
            c426270Ggo.e = false;
            AwemeDraft awemeDraft2 = (AwemeDraft) this.f3277m.get(i);
            if (awemeDraft2 == null || awemeDraft2.LJJZ() == null) {
                return;
            }
            c426270Ggo.a = awemeDraft2;
            if (c426270Ggo.d || c426270Ggo.e) {
                c426270Ggo.c.setVisibility(4);
            } else {
                c426270Ggo.c.setVisibility(0);
            }
            c426270Ggo.b.setText(awemeDraft2.LJJZ().getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c426270Ggo.c, new ACListenerS46S0100000_9(c426270Ggo, 44));
            return;
        }
        if (viewHolder instanceof C426690GhU) {
            int iLLIIIJ = ((AwemeDraft) this.f3277m.get(i)).LLIIIJ();
            TextView textView2 = ((C426690GhU) viewHolder).a;
            if (textView2 == null || iLLIIIJ < 0) {
                return;
            }
            textView2.setText(iLLIIIJ);
            return;
        }
        if (!(viewHolder instanceof C426650GhQ)) {
            return;
        }
        C426650GhQ c426650GhQ = (C426650GhQ) viewHolder;
        LiveModel livePublishModel = ((AwemeDraft) this.f3277m.get(i)).LJJLIIIJLLLLLLLZ();
        c426650GhQ.getClass();
        Intrinsics.checkNotNullParameter(livePublishModel, "livePublishModel");
        TextView textView3 = c426650GhQ.a;
        String liveType = livePublishModel.getLiveType();
        Boolean boolValueOf = Boolean.valueOf(livePublishModel.getSelfVideo());
        User liveAuthor = livePublishModel.getLiveAuthor();
        if (liveAuthor != null) {
            nickname = liveAuthor.getNickname();
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || TextUtils.isEmpty(nickname)) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('@');
            sb2.append(nickname);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (Intrinsics.areEqual(liveType, EnterInfiniBlockUtil.LIVE_HIGHLIGHT)) {
            Context context = textView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView3.setText(C426650GhQ.h2(context, R.string.__res_0x7f112002, CollectionsKt__CollectionsJVMKt.listOf(strRelease)));
        } else {
            Context context2 = textView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView3.setText(C426650GhQ.h2(context2, R.string.__res_0x7f111fff, CollectionsKt__CollectionsJVMKt.listOf(strRelease)));
        }
        TextView textView4 = c426650GhQ.b;
        String liveTime = livePublishModel.getLiveTime();
        if (TextUtils.isEmpty(liveTime)) {
            textView4.setText("");
        } else {
            Context context3 = textView4.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Intrinsics.checkNotNull(liveTime);
            textView4.setText(C426650GhQ.h2(context3, R.string.__res_0x7f112001, CollectionsKt__CollectionsJVMKt.listOf(liveTime)));
        }
        String liveType2 = livePublishModel.getLiveType();
        Map<String, String> trackExtras = livePublishModel.getTrackExtras();
        if (!Intrinsics.areEqual(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, liveType2)) {
            return;
        }
        final Map<String, String> map = new C426680GhT(trackExtras).LIZ;
        new AbstractC425950GgI(map) { // from class: X.0GhS
            public final Map<String, String> LIZ;

            @Override // X.AbstractC425950GgI
            public final Map<String, String> LIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = map;
            }
        }.LIZIZ("draft_video_show").LIZ();
    }

    @Override // X.InterfaceC415940GCn
    public final void qp(int i, BriefAwemeDraft briefAwemeDraft, boolean z) {
        throw null;
    }
}
