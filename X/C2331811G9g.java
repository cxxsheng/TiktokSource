package X;

import Y.AUListenerS232S0100000_50;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.DropDownView;
import com.ss.android.ugc.aweme.im.sdk.resource.DropDownAnimate;
import com.ss.android.ugc.exview.ExViewStub;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.1G9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331811G9g extends ExViewStub implements InterfaceC1725340utF<C1720880um3> {
    public DropDownView a;
    public final String b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1ccc;
    }

    @Override // X.InterfaceC1725340utF
    public final void stop() {
    }

    @Override // X.InterfaceC1725340utF
    public final String getTag() {
        return this.b;
    }

    @Override // X.InterfaceC1725340utF
    public final boolean LIZIZ(InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source instanceof C1720880um3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2331811G9g(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.b = "DropDown";
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DropDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.gkc);
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // X.InterfaceC1725340utF
    public final void LIZ(InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        int size;
        final String str;
        C1720880um3 t2 = (C1720880um3) interfaceC1725230ut4;
        Intrinsics.checkNotNullParameter(t2, "t");
        final DropDownAnimate dropDownAnimate = t2.LIZ;
        List<String> listLJIIL = dropDownAnimate.LJIIL();
        if (listLJIIL != null && (size = listLJIIL.size()) > 0) {
            int iNextInt = Random.Default.nextInt(size);
            List<String> listLJIIL2 = dropDownAnimate.LJIIL();
            if (listLJIIL2 != null) {
                str = listLJIIL2.get(iNextInt);
            } else {
                str = null;
            }
            String strLIZ = C1746310vR4.LIZ(str);
            if (new File(strLIZ).exists()) {
                LIZJ(dropDownAnimate, strLIZ);
            } else {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                C1746320vR5.LIZJ().LIZIZ(str, new InterfaceC1746370vRA() { // from class: X.1G9h
                    @Override // X.InterfaceC1746370vRA
                    public final void LIZIZ(double d) {
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void LIZJ(C558620Lon c558620Lon) {
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void onSuccess(String str2, UrlModel urlModel) {
                        long playTime;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        long j = jElapsedRealtime;
                        if (jElapsedRealtime2 - j < 2000) {
                            DropDownView dropDownView = this.a;
                            if (dropDownView != null) {
                                playTime = dropDownView.getPlayTime();
                            } else {
                                playTime = 0;
                            }
                            if (j > playTime) {
                                String strLIZ2 = C1746310vR4.LIZ(str);
                                if (new File(strLIZ2).exists()) {
                                    this.LIZJ(dropDownAnimate, strLIZ2);
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public final void LIZJ(DropDownAnimate dropDownAnimate, String str) {
        View rootView;
        View rootView2;
        DropDownAnimate dropDownAnimate2;
        int iIntValue;
        List<Integer> listLJIIJ;
        float fIntValue;
        List<Integer> listLJ;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        List<Float> listLIZJ;
        List<Float> listLIZJ2;
        List<Float> listLIZJ3;
        List<Float> listLIZJ4;
        int iIntValue2;
        long jLongValue;
        int iIntValue3;
        float fFloatValue8;
        int iIntValue4;
        float fFloatValue9;
        Float fLJII;
        List<Integer> listLIZLLL;
        List<Float> listLJFF;
        List<Integer> listLJ2;
        Long lLJIIIZ;
        List<Integer> listLJIIJ2;
        List<Float> listLJIIIIZZ;
        List<Float> listLJIIIIZZ2;
        List<Float> listLJFF2;
        List<Integer> listLJIIJ3;
        Integer numLJI;
        tryInflate();
        int i = 0;
        setVisibility(0);
        View parentView = getParentView();
        if (parentView != null && (rootView = parentView.getRootView()) != null) {
            int width = rootView.getWidth();
            View parentView2 = getParentView();
            if (parentView2 != null && (rootView2 = parentView2.getRootView()) != null) {
                int height = rootView2.getHeight();
                DropDownView dropDownView = this.a;
                if (dropDownView != null) {
                    dropDownView.LIZIZ(false);
                }
                DropDownView dropDownView2 = this.a;
                if (dropDownView2 != null) {
                    dropDownView2.p = width;
                    dropDownView2.q = height;
                    dropDownView2.setFilePath(str);
                }
                DropDownView dropDownView3 = this.a;
                if (dropDownView3 != null) {
                    Intrinsics.checkNotNullParameter(dropDownAnimate, "dropDownAnimate");
                    dropDownView3.a = dropDownAnimate;
                    dropDownView3.f10461m = true;
                    dropDownView3.o = SystemClock.elapsedRealtime();
                    if (dropDownView3.a != null && dropDownView3.p > 0 && dropDownView3.q > 0 && dropDownView3.b.size() == 0 && (dropDownAnimate2 = dropDownView3.a) != null && dropDownAnimate2.LIZIZ()) {
                        DropDownAnimate dropDownAnimate3 = dropDownView3.a;
                        if (dropDownAnimate3 != null && (numLJI = dropDownAnimate3.LJI()) != null) {
                            iIntValue = numLJI.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iDip2Px = (int) ((iIntValue * dropDownView3.p) / UIUtils.dip2Px(dropDownView3.getContext(), 375.0f));
                        DropDownAnimate dropDownAnimate4 = dropDownView3.a;
                        List<Integer> listLIZLLL2 = null;
                        if (dropDownAnimate4 != null) {
                            listLJIIJ = dropDownAnimate4.LJIIJ();
                        } else {
                            listLJIIJ = null;
                        }
                        int iLIZ = DropDownView.LIZ(listLJIIJ);
                        Context context = dropDownView3.getContext();
                        DropDownAnimate dropDownAnimate5 = dropDownView3.a;
                        if (dropDownAnimate5 != null && (listLJIIJ3 = dropDownAnimate5.LJIIJ()) != null) {
                            fIntValue = listLJIIJ3.get(1).intValue();
                        } else {
                            fIntValue = 0.0f;
                        }
                        float fDip2Px = UIUtils.dip2Px(context, fIntValue);
                        DropDownAnimate dropDownAnimate6 = dropDownView3.a;
                        if (dropDownAnimate6 != null) {
                            listLJ = dropDownAnimate6.LJ();
                        } else {
                            listLJ = null;
                        }
                        int iLIZ2 = DropDownView.LIZ(listLJ);
                        DropDownAnimate dropDownAnimate7 = dropDownView3.a;
                        if (dropDownAnimate7 != null && (listLJFF2 = dropDownAnimate7.LJFF()) != null && listLJFF2.size() >= 2) {
                            fFloatValue = listLJFF2.get(1).floatValue() - listLJFF2.get(0).floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        DropDownAnimate dropDownAnimate8 = dropDownView3.a;
                        if (dropDownAnimate8 != null) {
                            listLIZLLL2 = dropDownAnimate8.LIZLLL();
                        }
                        int iLIZ3 = DropDownView.LIZ(listLIZLLL2);
                        DropDownAnimate dropDownAnimate9 = dropDownView3.a;
                        if (dropDownAnimate9 != null && (listLJIIIIZZ2 = dropDownAnimate9.LJIIIIZZ()) != null) {
                            fFloatValue2 = listLJIIIIZZ2.get(0).floatValue();
                        } else {
                            fFloatValue2 = 1.0f;
                        }
                        dropDownView3.g = fFloatValue2;
                        DropDownAnimate dropDownAnimate10 = dropDownView3.a;
                        if (dropDownAnimate10 != null && (listLJIIIIZZ = dropDownAnimate10.LJIIIIZZ()) != null) {
                            fFloatValue3 = listLJIIIIZZ.get(1).floatValue();
                        } else {
                            fFloatValue3 = 0.0f;
                        }
                        dropDownView3.h = fFloatValue3;
                        dropDownView3.b.clear();
                        int i2 = 0;
                        while (i2 < iDip2Px) {
                            C2331831G9i c2331831G9i = new C2331831G9i();
                            float fNextFloat = dropDownView3.c.nextFloat() * iLIZ;
                            DropDownAnimate dropDownAnimate11 = dropDownView3.a;
                            if (dropDownAnimate11 != null && (listLJIIJ2 = dropDownAnimate11.LJIIJ()) != null) {
                                iIntValue2 = listLJIIJ2.get(i).intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            int iDip2Px2 = (int) UIUtils.dip2Px(dropDownView3.getContext(), fNextFloat + iIntValue2);
                            c2331831G9i.LIZJ = iDip2Px2;
                            c2331831G9i.LIZLLL = iDip2Px2 / fDip2Px;
                            DropDownAnimate dropDownAnimate12 = dropDownView3.a;
                            if (dropDownAnimate12 != null && (lLJIIIZ = dropDownAnimate12.LJIIIZ()) != null) {
                                jLongValue = lLJIIIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            c2331831G9i.LJI = i2 * jLongValue;
                            float fNextFloat2 = dropDownView3.c.nextFloat();
                            int i3 = dropDownView3.p;
                            int i4 = c2331831G9i.LIZJ;
                            int i5 = (int) (fNextFloat2 * (i3 - i4));
                            c2331831G9i.LIZ = i5;
                            c2331831G9i.LIZIZ = -i4;
                            Context context2 = dropDownView3.getContext();
                            float fNextFloat3 = dropDownView3.c.nextFloat() * iLIZ2;
                            DropDownAnimate dropDownAnimate13 = dropDownView3.a;
                            if (dropDownAnimate13 != null && (listLJ2 = dropDownAnimate13.LJ()) != null) {
                                iIntValue3 = listLJ2.get(i).intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            c2331831G9i.LJ = i5 + ((int) UIUtils.dip2Px(context2, fNextFloat3 + iIntValue3));
                            float fNextFloat4 = dropDownView3.c.nextFloat() * fFloatValue;
                            DropDownAnimate dropDownAnimate14 = dropDownView3.a;
                            if (dropDownAnimate14 != null && (listLJFF = dropDownAnimate14.LJFF()) != null) {
                                fFloatValue8 = listLJFF.get(i).floatValue();
                            } else {
                                fFloatValue8 = 0.0f;
                            }
                            c2331831G9i.LJFF = (int) (dropDownView3.q * (fNextFloat4 + fFloatValue8));
                            float fNextFloat5 = dropDownView3.c.nextFloat() * iLIZ3;
                            DropDownAnimate dropDownAnimate15 = dropDownView3.a;
                            if (dropDownAnimate15 != null && (listLIZLLL = dropDownAnimate15.LIZLLL()) != null) {
                                iIntValue4 = listLIZLLL.get(i).intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            long jDip2Px = (long) (((c2331831G9i.LJFF - c2331831G9i.LIZIZ) * 1000) / UIUtils.dip2Px(dropDownView3.getContext(), fNextFloat5 + iIntValue4));
                            c2331831G9i.LJIIIIZZ = jDip2Px;
                            float f = jDip2Px;
                            DropDownAnimate dropDownAnimate16 = dropDownView3.a;
                            if (dropDownAnimate16 != null && (fLJII = dropDownAnimate16.LJII()) != null) {
                                fFloatValue9 = fLJII.floatValue();
                            } else {
                                fFloatValue9 = 0.0f;
                            }
                            c2331831G9i.LJII = (long) (f * fFloatValue9);
                            long j = c2331831G9i.LJIIIIZZ + c2331831G9i.LJI;
                            if (j > dropDownView3.j) {
                                dropDownView3.j = j;
                            }
                            dropDownView3.b.add(c2331831G9i);
                            i2++;
                            i = 0;
                        }
                        int i6 = (int) fDip2Px;
                        dropDownView3.f = C1745420vPd.LJIILIIL(dropDownView3.n, new BitmapFactory.Options(), i6, i6);
                        DropDownAnimate dropDownAnimate17 = dropDownView3.a;
                        if (dropDownAnimate17 != null && (listLIZJ4 = dropDownAnimate17.LIZJ()) != null) {
                            fFloatValue4 = listLIZJ4.get(0).floatValue();
                        } else {
                            fFloatValue4 = 0.0f;
                        }
                        DropDownAnimate dropDownAnimate18 = dropDownView3.a;
                        if (dropDownAnimate18 != null && (listLIZJ3 = dropDownAnimate18.LIZJ()) != null) {
                            fFloatValue5 = listLIZJ3.get(1).floatValue();
                        } else {
                            fFloatValue5 = 0.0f;
                        }
                        DropDownAnimate dropDownAnimate19 = dropDownView3.a;
                        if (dropDownAnimate19 != null && (listLIZJ2 = dropDownAnimate19.LIZJ()) != null) {
                            fFloatValue6 = listLIZJ2.get(2).floatValue();
                        } else {
                            fFloatValue6 = 1.0f;
                        }
                        DropDownAnimate dropDownAnimate20 = dropDownView3.a;
                        if (dropDownAnimate20 != null && (listLIZJ = dropDownAnimate20.LIZJ()) != null) {
                            fFloatValue7 = listLIZJ.get(3).floatValue();
                        } else {
                            fFloatValue7 = 1.0f;
                        }
                        dropDownView3.l = new InterpolatorC827910WTa(fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dropDownView3.i = valueAnimatorOfFloat;
                        if (valueAnimatorOfFloat != null) {
                            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                        }
                        ValueAnimator valueAnimator = dropDownView3.i;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(dropDownView3.j);
                        }
                        ValueAnimator valueAnimator2 = dropDownView3.i;
                        if (valueAnimator2 != null) {
                            valueAnimator2.addUpdateListener(new AUListenerS232S0100000_50(dropDownView3, 25));
                        }
                        ValueAnimator valueAnimator3 = dropDownView3.i;
                        if (valueAnimator3 != null) {
                            valueAnimator3.start();
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}
