package X;

import Y.AComparatorS63S0000000_9;
import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.map.api.IMapService;
import com.bytedance.map.api.model.BDLatLng;
import com.bytedance.map.api.model.BDMarkerOptions;
import com.bytedance.map.api.model.IMarker;
import com.bytedance.map.api.model.IPolygon;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1I7V, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7V {
    public static int LJIJI;
    public final Context LIZ;
    public final C1I7W LIZIZ;
    public C1I7X LIZJ;
    public boolean LIZLLL;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILJJIL;
    public IPolygon LJIILL;
    public boolean LJ = true;
    public boolean LJFF = true;
    public int LJIILIIL = -1;
    public final List<BDLatLng> LJIILLIIL = new ArrayList();
    public final Map<Integer, Integer> LJIIZILJ = new HashMap();
    public final List<IMarker> LJIJ = new ArrayList();

    public final View LIZJ() {
        return LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d23b6, (ViewGroup) null);
    }

    public final void LJIIIZ() {
        if (this.LJIILL == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ((ArrayList) this.LJIILLIIL).size(); i += 2) {
            arrayList.add(((ArrayList) this.LJIILLIIL).get(i));
        }
        this.LJIILL.updatePoints(arrayList);
    }

    public final void LJII() {
        C1I7X c1i7x;
        if (this.LJIIJJI && this.LJIIL && (c1i7x = this.LIZJ) != null) {
            c1i7x.onEditEnd(this.LJIILL);
        }
        this.LJIIJJI = false;
        this.LJIIL = false;
        this.LJIILJJIL = false;
        this.LJIILIIL = -1;
        C1I7W c1i7w = this.LIZIZ;
        boolean z = this.LIZLLL;
        IMapService iMapService = c1i7w.a;
        if (iMapService != null) {
            iMapService.setRotateGesturesEnabled(z);
        }
        C1I7W c1i7w2 = this.LIZIZ;
        boolean z2 = this.LJFF;
        IMapService iMapService2 = c1i7w2.a;
        if (iMapService2 != null) {
            iMapService2.setScrollGesturesEnabled(z2);
        }
        C1I7W c1i7w3 = this.LIZIZ;
        boolean z3 = this.LJ;
        IMapService iMapService3 = c1i7w3.a;
        if (iMapService3 != null) {
            iMapService3.setZoomGesturesEnabled(z3);
        }
        C1I7W c1i7w4 = this.LIZIZ;
        boolean z4 = this.LJI;
        IMapService iMapService4 = c1i7w4.a;
        if (iMapService4 != null) {
            iMapService4.setTiltGesturesEnabled(z4);
        }
    }

    public final void LJIIIIZZ(IPolygon iPolygon) {
        if (iPolygon != null && iPolygon.equals(this.LJIILL)) {
            this.LJIILL = null;
            Iterator it = ((ArrayList) this.LJIJ).iterator();
            while (it.hasNext()) {
                IMarker iMarker = (IMarker) it.next();
                if (iMarker != null) {
                    iMarker.destroy();
                }
            }
            ((ArrayList) this.LJIJ).clear();
            ((ArrayList) this.LJIILLIIL).clear();
            this.LIZLLL = false;
            this.LJ = true;
            this.LJFF = true;
            this.LJI = false;
        }
    }

    public final void LJI(BDLatLng bDLatLng) {
        int size = ((ArrayList) this.LJIILLIIL).size();
        int i = this.LJIILIIL;
        int i2 = ((i - 2) + size) % size;
        int i3 = ((i - 1) + size) % size;
        BDLatLng bDLatLngLIZIZ = LIZIZ((BDLatLng) ((ArrayList) this.LJIILLIIL).get(i2), bDLatLng);
        ((IMarker) ((ArrayList) this.LJIJ).get(i3)).updatePosition(bDLatLngLIZIZ);
        ((ArrayList) this.LJIILLIIL).remove(i3);
        ((ArrayList) this.LJIILLIIL).add(i3, new BDLatLng(bDLatLngLIZIZ, false));
        int i4 = this.LJIILIIL;
        ((IMarker) ((ArrayList) this.LJIJ).get(i4)).updatePosition(bDLatLng);
        ((ArrayList) this.LJIILLIIL).remove(i4);
        ((ArrayList) this.LJIILLIIL).add(i4, new BDLatLng(bDLatLng, true));
        int i5 = this.LJIILIIL;
        int i6 = ((i5 + 1) + size) % size;
        BDLatLng bDLatLngLIZIZ2 = LIZIZ((BDLatLng) ((ArrayList) this.LJIILLIIL).get(((i5 + 2) + size) % size), bDLatLng);
        ((IMarker) ((ArrayList) this.LJIJ).get(i6)).updatePosition(bDLatLngLIZIZ2);
        ((ArrayList) this.LJIILLIIL).remove(i6);
        ((ArrayList) this.LJIILLIIL).add(i6, new BDLatLng(bDLatLngLIZIZ2, false));
        LJIIIZ();
    }

    public synchronized void onTouchEvent(MotionEvent motionEvent) {
        C1I7X c1i7x;
        if (this.LJIILL == null) {
            return;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.LJIIIZ = (int) motionEvent.getX();
                    this.LJIIJ = (int) motionEvent.getY();
                    int i = this.LJII;
                    int i2 = this.LJIIIIZZ;
                    int i3 = this.LJIIIZ;
                    if (!this.LJIIL) {
                        if (((int) Math.sqrt(Math.pow(i - i3, 2.0d) + Math.pow(i2 - r5, 2.0d))) > ((int) ((5.0f * this.LIZ.getResources().getDisplayMetrics().density) + 0.5f))) {
                            this.LJIIL = true;
                            if (this.LJIIJJI && (c1i7x = this.LIZJ) != null) {
                                c1i7x.onEditStart(this.LJIILL);
                            }
                        }
                    }
                    if (this.LJIIJJI && this.LJIIL) {
                        if (this.LJIILIIL == -1) {
                        } else {
                            LJFF(this.LJIIIZ, this.LJIIJ);
                        }
                    }
                }
            } else {
                LJII();
            }
        } else {
            this.LJII = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.LJIIIIZZ = y;
            LJ(this.LJII, y);
        }
    }

    public final void LIZLLL(int i) {
        if (((ArrayList) this.LJIILLIIL).size() <= 6) {
            return;
        }
        if (i == 0) {
            List<BDLatLng> list = this.LJIILLIIL;
            BDLatLng bDLatLngLIZIZ = LIZIZ((BDLatLng) ((ArrayList) list).get(((ArrayList) list).size() - 2), (BDLatLng) ((ArrayList) this.LJIILLIIL).get(2));
            List<IMarker> list2 = this.LJIJ;
            ((IMarker) ((ArrayList) list2).get(((ArrayList) list2).size() - 1)).destroy();
            ((IMarker) ((ArrayList) this.LJIJ).get(1)).destroy();
            ((IMarker) ((ArrayList) this.LJIJ).get(0)).destroy();
            List<IMarker> list3 = this.LJIJ;
            ((ArrayList) list3).remove(((ArrayList) list3).size() - 1);
            ((ArrayList) this.LJIJ).remove(1);
            ((ArrayList) this.LJIJ).remove(0);
            List<BDLatLng> list4 = this.LJIILLIIL;
            ((ArrayList) list4).remove(((ArrayList) list4).size() - 1);
            ((ArrayList) this.LJIILLIIL).remove(1);
            ((ArrayList) this.LJIILLIIL).remove(0);
            ((ArrayList) this.LJIJ).add(LIZ(bDLatLngLIZIZ, LIZJ()));
            ((ArrayList) this.LJIILLIIL).add(new BDLatLng(bDLatLngLIZIZ, false));
        } else {
            BDLatLng bDLatLng = (BDLatLng) ((ArrayList) this.LJIILLIIL).get(i - 2);
            List<BDLatLng> list5 = this.LJIILLIIL;
            BDLatLng bDLatLngLIZIZ2 = LIZIZ(bDLatLng, (BDLatLng) ((ArrayList) list5).get((i + 2) % ((ArrayList) list5).size()));
            int i2 = i + 1;
            ((IMarker) ((ArrayList) this.LJIJ).get(i2)).destroy();
            ((IMarker) ((ArrayList) this.LJIJ).get(i)).destroy();
            int i3 = i - 1;
            ((IMarker) ((ArrayList) this.LJIJ).get(i3)).destroy();
            ((ArrayList) this.LJIJ).remove(i2);
            ((ArrayList) this.LJIJ).remove(i);
            ((ArrayList) this.LJIJ).remove(i3);
            ((ArrayList) this.LJIILLIIL).remove(i2);
            ((ArrayList) this.LJIILLIIL).remove(i);
            ((ArrayList) this.LJIILLIIL).remove(i3);
            ((ArrayList) this.LJIJ).add(i3, LIZ(bDLatLngLIZIZ2, LIZJ()));
            ((ArrayList) this.LJIILLIIL).add(i3, new BDLatLng(bDLatLngLIZIZ2, false));
        }
        LJIIIZ();
    }

    public final IMarker LIZ(BDLatLng bDLatLng, View view) {
        BDMarkerOptions bDMarkerOptions = new BDMarkerOptions();
        bDMarkerOptions.LIZIZ = bDLatLng;
        bDMarkerOptions.LIZLLL = view;
        return this.LIZIZ.LIZ(bDMarkerOptions);
    }

    public C1I7V(Context context, C1I7W c1i7w) {
        this.LIZ = context;
        this.LIZIZ = c1i7w;
        LJIJI = (int) ((30.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final BDLatLng LIZIZ(BDLatLng bDLatLng, BDLatLng bDLatLng2) {
        Point pointLJII = this.LIZIZ.LJII(bDLatLng);
        Point pointLJII2 = this.LIZIZ.LJII(bDLatLng2);
        if (pointLJII == null) {
            pointLJII = new Point(0, 0);
        }
        if (pointLJII2 == null) {
            pointLJII2 = new Point(0, 0);
        }
        int i = pointLJII.x;
        int i2 = pointLJII2.x;
        int i3 = (i & i2) + ((i ^ i2) >> 1);
        int i4 = pointLJII.y;
        int i5 = pointLJII2.y;
        Point point = new Point(i3, (i4 & i5) + ((i4 ^ i5) >> 1));
        IMapService iMapService = this.LIZIZ.a;
        if (iMapService == null) {
            return null;
        }
        return iMapService.transPointToLatLng(point);
    }

    public final void LJ(int i, int i2) {
        ((HashMap) this.LJIIZILJ).clear();
        for (int i3 = 0; i3 < ((ArrayList) this.LJIILLIIL).size(); i3++) {
            if (this.LIZIZ.LJII((BDLatLng) ((ArrayList) this.LJIILLIIL).get(i3)) != null) {
                ((HashMap) this.LJIIZILJ).put(Integer.valueOf(i3), Integer.valueOf((int) Math.sqrt(Math.pow(i - r3.x, 2.0d) + Math.pow(i2 - r3.y, 2.0d))));
            }
        }
        ArrayList arrayList = new ArrayList(((HashMap) this.LJIIZILJ).entrySet());
        Collections.sort(arrayList, new AComparatorS63S0000000_9(20));
        int iIntValue = ((Integer) ((Map.Entry) arrayList.get(0)).getValue()).intValue();
        int[] iArr = {((Integer) ((Map.Entry) arrayList.get(0)).getKey()).intValue(), iIntValue};
        if (iIntValue < LJIJI) {
            this.LJIIJJI = true;
            IMapService iMapService = this.LIZIZ.a;
            if (iMapService != null) {
                iMapService.setAllGesturesEnabled(false);
            }
            int i4 = iArr[0];
            this.LJIILIIL = i4;
            this.LJIILJJIL = ((BDLatLng) ((ArrayList) this.LJIILLIIL).get(i4)).LIZJ;
        }
    }

    public final void LJFF(int i, int i2) {
        BDLatLng bDLatLngTransPointToLatLng;
        C1I7W c1i7w = this.LIZIZ;
        Point point = new Point(i, i2);
        IMapService iMapService = c1i7w.a;
        if (iMapService == null) {
            bDLatLngTransPointToLatLng = null;
        } else {
            bDLatLngTransPointToLatLng = iMapService.transPointToLatLng(point);
        }
        if (this.LJIILJJIL) {
            LJI(bDLatLngTransPointToLatLng);
        } else {
            BDLatLng bDLatLngLIZIZ = LIZIZ((BDLatLng) ((ArrayList) this.LJIILLIIL).get(this.LJIILIIL - 1), bDLatLngTransPointToLatLng);
            ((ArrayList) this.LJIJ).add(this.LJIILIIL, LIZ(bDLatLngLIZIZ, LIZJ()));
            ((ArrayList) this.LJIILLIIL).add(this.LJIILIIL, new BDLatLng(bDLatLngLIZIZ, false));
            ((IMarker) ((ArrayList) this.LJIJ).get(this.LJIILIIL + 1)).destroy();
            ((ArrayList) this.LJIJ).remove(this.LJIILIIL + 1);
            ((ArrayList) this.LJIILLIIL).remove(this.LJIILIIL + 1);
            ((ArrayList) this.LJIJ).add(this.LJIILIIL + 1, LIZ(bDLatLngTransPointToLatLng, LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d23b1, (ViewGroup) null)));
            ((ArrayList) this.LJIILLIIL).add(this.LJIILIIL + 1, new BDLatLng(bDLatLngTransPointToLatLng, true));
            BDLatLng bDLatLngLIZIZ2 = LIZIZ((BDLatLng) ((ArrayList) this.LJIILLIIL).get((this.LJIILIIL + 2) % ((ArrayList) this.LJIILLIIL).size()), bDLatLngTransPointToLatLng);
            ((ArrayList) this.LJIJ).add(this.LJIILIIL + 2, LIZ(bDLatLngLIZIZ2, LIZJ()));
            ((ArrayList) this.LJIILLIIL).add(this.LJIILIIL + 2, new BDLatLng(bDLatLngLIZIZ2, false));
            this.LJIILJJIL = true;
            this.LJIILIIL++;
            LJI(bDLatLngTransPointToLatLng);
        }
        C1I7X c1i7x = this.LIZJ;
        if (c1i7x != null) {
            c1i7x.onEdit(this.LJIILL);
        }
    }
}
