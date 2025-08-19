package X;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.1HnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372651HnY implements InterfaceC2372641HnX {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public TimeZone g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;

    public C2372651HnY() {
    }

    public C2372651HnY(Calendar calendar) {
        Date time = calendar.getTime();
        TimeZone timeZone = calendar.getTimeZone();
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(timeZone);
        gregorianCalendar.setTime(time);
        this.a = gregorianCalendar.get(1);
        this.b = gregorianCalendar.get(2) + 1;
        this.c = gregorianCalendar.get(5);
        this.d = gregorianCalendar.get(11);
        this.e = gregorianCalendar.get(12);
        this.f = gregorianCalendar.get(13);
        this.h = gregorianCalendar.get(14) * 1000000;
        this.g = gregorianCalendar.getTimeZone();
        this.k = true;
        this.j = true;
        this.i = true;
    }

    @Override // X.InterfaceC2372641HnX
    public final int G() {
        return this.h;
    }

    public final void LIZIZ(int i) {
        if (i < 1) {
            this.c = 1;
        } else if (i > 31) {
            this.c = 31;
        } else {
            this.c = i;
        }
        this.i = true;
    }

    public final void LIZJ(int i) {
        this.d = Math.min(Math.abs(i), 23);
        this.j = true;
    }

    public final void LIZLLL(int i) {
        this.e = Math.min(Math.abs(i), 59);
        this.j = true;
    }

    public final void LJ(int i) {
        if (i < 1) {
            this.b = 1;
        } else if (i > 12) {
            this.b = 12;
        } else {
            this.b = i;
        }
        this.i = true;
    }

    public final void LJFF(int i) {
        this.h = i;
        this.j = true;
    }

    public final void LJI(int i) {
        this.f = Math.min(Math.abs(i), 59);
        this.j = true;
    }

    public final void LJII(TimeZone timeZone) {
        this.g = timeZone;
        this.j = true;
        this.k = true;
    }

    public final void LJIIIIZZ(int i) {
        this.a = Math.min(Math.abs(i), 9999);
        this.i = true;
    }

    @Override // X.InterfaceC2372641HnX
    public final boolean LJLIIIL() {
        return this.k;
    }

    @Override // X.InterfaceC2372641HnX
    public final int LLLIIIL() {
        return this.c;
    }

    @Override // X.InterfaceC2372641HnX
    public final Calendar Q1() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        if (this.k) {
            gregorianCalendar.setTimeZone(this.g);
        }
        gregorianCalendar.set(1, this.a);
        gregorianCalendar.set(2, this.b - 1);
        gregorianCalendar.set(5, this.c);
        gregorianCalendar.set(11, this.d);
        gregorianCalendar.set(12, this.e);
        gregorianCalendar.set(13, this.f);
        gregorianCalendar.set(14, this.h / 1000000);
        return gregorianCalendar;
    }

    @Override // X.InterfaceC2372641HnX
    public final int a2() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        InterfaceC2372641HnX interfaceC2372641HnX = (InterfaceC2372641HnX) obj;
        long timeInMillis = Q1().getTimeInMillis() - interfaceC2372641HnX.Q1().getTimeInMillis();
        if (timeInMillis == 0) {
            timeInMillis = this.h - interfaceC2372641HnX.G();
        }
        return (int) Math.signum(timeInMillis);
    }

    @Override // X.InterfaceC2372641HnX
    public final int getHour() {
        return this.d;
    }

    @Override // X.InterfaceC2372641HnX
    public final int getMinute() {
        return this.e;
    }

    @Override // X.InterfaceC2372641HnX
    public final int getSecond() {
        return this.f;
    }

    @Override // X.InterfaceC2372641HnX
    public final TimeZone getTimeZone() {
        return this.g;
    }

    @Override // X.InterfaceC2372641HnX
    public final int getYear() {
        return this.a;
    }

    @Override // X.InterfaceC2372641HnX
    public final boolean hasTime() {
        return this.j;
    }

    @Override // X.InterfaceC2372641HnX
    public final boolean v1() {
        return this.i;
    }

    public final String toString() {
        return C2372631HnW.LIZ(this);
    }
}
